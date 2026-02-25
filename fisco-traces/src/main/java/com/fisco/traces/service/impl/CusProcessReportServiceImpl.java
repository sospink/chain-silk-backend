package com.fisco.traces.service.impl;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.common.utils.DateUtils;
import com.fisco.common.utils.ServletUtils;
import com.fisco.common.utils.uuid.IdUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.*;
import com.fisco.traces.domain.customized.CusProcess;
import com.fisco.traces.domain.silk.TraceTransport;
import com.fisco.traces.domain.vo.WormVo;
import com.fisco.traces.mapper.*;
import com.fisco.traces.mapper.customized.CusProcessMapper;
import com.fisco.traces.mapper.silk.TraceTransportMapper;
import com.fisco.traces.service.handle.silk.FarmerService;
import com.fisco.traces.utils.OrderStatus;
import com.fisco.traces.utils.TimeStampFormatUtil;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.service.ICusProcessReportService;

/**
 * 加工过程管理Service业务层处理
 * 
 * @author fisco
 * @date 2025-06-10
 */
@Slf4j
@Service
public class CusProcessReportServiceImpl implements ICusProcessReportService
{
    /**
     * 交易类型常量
     */
    private static final String TYPE_PROCESS_REPORT = "工序上报";
    
    /**
     * 交易状态常量
     */
    private static final String TRANS_STATUS_ON_CHAIN = "已上链";
    
    @Autowired
    private CusProcessReportMapper cusProcessReportMapper;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private CusTransMapper cusTransMapper;

    @Autowired
    private TraceOrdersMapper traceOrdersMapper;

    @Autowired
    private FarmerService farmerService;

    @Autowired
    private TraceTransportMapper traceTransportMapper;

    @Autowired
    private CusProcessMapper cusProcessMapper;

    @Autowired
    private CusOrderTraceMapMapper cusOrderTraceMapMapper;

    /**
     * 查询加工过程管理
     * 
     * @param id 加工过程管理ID
     * @return 加工过程管理
     */
    @Override
    public CusProcessReport selectCusProcessReportById(String id)
    {
        return cusProcessReportMapper.selectCusProcessReportById(id);
    }

    /**
     * 查询加工过程管理列表
     * 
     * @param cusProcessReport 加工过程管理
     * @return 加工过程管理
     */
    @Override
    public List<CusProcessReport> selectCusProcessReportList(CusProcessReport cusProcessReport)
    {
        return cusProcessReportMapper.selectCusProcessReportList(cusProcessReport);
    }

    /**
     * 新增加工过程管理
     * 
     * @param cusProcessReport 加工过程管理
     * @return 结果
     */
    @Override
    public int insertCusProcessReport(CusProcessReport cusProcessReport)
    {
        System.out.println(cusProcessReport);
        // 查询当前的用户
        SysUser user = tokenService.getLoginUser(ServletUtils.getRequest()).getUser();

        // 获取当前的工序名称
        String processName = cusProcessReport.getProcessName();
        String orderId = cusProcessReport.getOrderId();
        TraceOrders traceOrders = traceOrdersMapper.selectTraceOrdersById(orderId);
        CusProcess cusProcess = cusProcessMapper.selectCusProcessByOrderIdAndName(orderId, cusProcessReport.getProcessName());

        // 构造参数
        ArrayList<Object> params = new ArrayList<>();
        params.add(orderId);
        params.add("已完成");
        params.add(DateUtils.getNowDate().toString());
        String functionName = "";
        
        // 检查前一阶段是否完成
        try {
            if (processName.equals("打样")) {
                // 查询原材料的加工过程是否已经完成
                JSONArray getRawMaterialDetails = getProcessStatusByOrderId(orderId, "getRawMaterialDetails");
                System.out.println(getRawMaterialDetails.getString(7));
                if (getRawMaterialDetails == null || !getRawMaterialDetails.getString(7).equals("已完成")) {
                    log.info("原材料阶段未完成，无法上报打样工序，订单ID: " + orderId);
                    return 0;
                }
                functionName = "updateWeavingStatus";
                traceOrders.setStatus(OrderStatus.WEAVING.STATUS);
                cusProcess.setWeavingStatus(1);
            } else if (processName.equals("绣制")) {
                // 查询打样的加工过程是否已经完成
                JSONArray getWeavingDetails = getProcessStatusByOrderId(orderId, "getWeavingDetails");
                if (getWeavingDetails == null || !getWeavingDetails.getString(5).equals("已完成")) {
                    log.info("打样阶段未完成，无法上报绣制工序，订单ID: " + orderId);
                    return 0;
                }
                functionName = "updatePrintDyeingStatus";
                traceOrders.setStatus(OrderStatus.DYEING.STATUS);
                cusProcess.setPrintStatus(1);
            } else if (processName.equals("定型")) {
                JSONArray getPrintDyeingDetails = getProcessStatusByOrderId(orderId, "getPrintDyeingDetails");
                if (getPrintDyeingDetails == null || !getPrintDyeingDetails.getString(6).equals("已完成")) {
                    log.info("绣制阶段未完成，无法上报定型工序，订单ID: " + orderId);
                    return 0;
                }
                functionName = "updateSeamStatus";
                traceOrders.setStatus(OrderStatus.SEWING.STATUS);
                cusProcess.setSeamStatus(1);
            } else if (processName.equals("包装")) {
                JSONArray getSeamDetails = getProcessStatusByOrderId(orderId, "getSeamDetails");
                if (getSeamDetails == null || !getSeamDetails.getString(5).equals("已完成")) {
                    log.info("定型阶段未完成，无法上报包装工序，订单ID: " + orderId);
                    return 0;
                }
                functionName = "updatePackagStatus";
                traceOrders.setStatus(OrderStatus.PACKAGING.STATUS);
                cusProcess.setPackageStatus(1);
            } else {
                log.error("没有该工序");
                return 0;
            }
        } catch (Exception e) {
            log.error("检查前一阶段状态时发生错误", e);
            return 0;
        }


        int success = ReportTransSuccessResponse(cusProcessReport, cusProcess, user, functionName, params, traceOrders);
        return success;
    }

    /**
     * ===================================================================
     * 工序上报成功后的区块链上链与交易记录核心逻辑
     * ===================================================================
     * 
     * 功能说明：
     * 当工序上报通过前置检查后，该方法负责完成以下关键操作：
     * 1. 更新工序状态到数据库（标记当前工序已完成）
     * 2. 保存工序上报记录（生成唯一ID并持久化）
     * 3. 调用区块链合约上链（核心：数据不可篡改）
     * 4. 记录交易哈希和区块号（核心：可追溯性）
     * 5. 更新订单状态（实现流程自动化）
     * 
     * 核心亮点：
     * 1、 区块链自动上链 - 通过FISCO-BCOS联盟链保证数据不可篡改
     * 2、交易哈希记录 - 区块哈希和区块号可永久追溯验证
     * 3、数据库与链上数据同步 - 双重保障，确保数据一致性
     * 4、订单状态自动更新 - 流程自动化，减少人工干预
     * 
     * 技术要点：
     * - 使用 FISCO-BCOS 联盟链进行数据上链
     * - 通过 WeBASE-Front 与区块链交互
     * - 交易哈希作为唯一标识，可永久查询
     * 
     * @param cusProcessReport 工序上报数据对象，包含工序名称、订单ID等信息
     * @param cusProcess 工序信息对象，用于更新工序状态（如：weavingStatus=1表示打样完成）
     * @param user 当前操作用户，包含链上账户地址等信息
     * @param functionName 区块链合约函数名（如：updateWeavingStatus、updatePrintDyeingStatus等）
     * @param params 合约调用参数列表，包含订单ID、状态、时间等信息
     * @param traceOrders 订单信息对象，用于更新订单状态
     * @return 返回数据库插入结果（1=成功，0=失败）
     * 
     * @author fisco
     * @date 2025-06-10
     * ===================================================================
     */
    private int ReportTransSuccessResponse(CusProcessReport cusProcessReport, CusProcess cusProcess, SysUser user, String functionName, ArrayList<Object> params, TraceOrders traceOrders) {
        // ========== 第一步：更新工序状态到数据库 ==========
        // 说明：如果工序信息存在，更新其状态（如：weavingStatus=1 表示打样完成）
        // 作用：为后续流程提供状态依据，确保数据一致性
        if (cusProcess != null) {
            cusProcessMapper.updateCusProcess(cusProcess);
            log.info("工序状态已更新，工序ID: {}", cusProcess.getProcessId());
        }

        // ========== 第二步：生成唯一ID并保存工序上报记录 ==========
        // 说明：为工序上报记录生成UUID，确保每条记录的唯一性
        // 作用：保存工序上报的详细信息，便于后续查询和追溯
        cusProcessReport.setId(IdUtils.randomUUID());
        int success = cusProcessReportMapper.insertCusProcessReport(cusProcessReport);
        log.info("工序上报记录已保存，记录ID: {}", cusProcessReport.getId());

        // ========== 第三步：调用区块链合约上链（核心：数据不可篡改）==========
        // 说明：
        // 1. TraceWebaseHttpUrl.writeContract() 通过 WeBASE-Front 与 FISCO-BCOS 联盟链交互
        // 2. user.getChainAccount() 获取用户的链上账户地址
        // 3. functionName 是合约函数名（如：updateWeavingStatus、updatePrintDyeingStatus等）
        // 4. params 包含订单ID、状态、时间等参数
        // 5. 返回的 transaction 包含交易哈希、区块号等关键信息
        // 作用：将工序完成信息写入区块链，保证数据不可篡改，增强可信度
        JSONObject transaction = TraceWebaseHttpUrl
                .writeContract(user.getChainAccount(), functionName, params);

        // ========== 第四步：记录交易哈希和区块号（核心：可追溯性）==========
        if (transaction != null) {
            // 4.1 提取区块链返回的关键信息
            // blockHash: 区块哈希，作为唯一标识，可永久追溯
            // blockNumber: 区块号，标识数据在链上的位置（区块高度）
            String blockHash = transaction.getString("blockHash");
            Integer blockNumber = transaction.getInteger("blockNumber");

            // 4.2 创建交易记录对象，保存到数据库
            // 说明：将区块链交易信息保存到数据库，便于快速查询和展示
            CusTrans cusTrans = new CusTrans();
            cusTrans.setId(cusProcessReport.getId());           // 使用上报记录ID作为交易主键，建立关联
            cusTrans.setType(TYPE_PROCESS_REPORT);               // 交易类型标识，便于分类查询
            cusTrans.setTransHash(blockHash);                   // 交易哈希（可永久追溯）
            cusTrans.setTransBlock(blockNumber);                // 区块号（区块位置）
            cusTrans.setTransStatus(TRANS_STATUS_ON_CHAIN);     // 交易状态标识

            // 4.3 保存交易记录到数据库
            // 作用：建立数据库记录与区块链交易的关联，实现双重保障
            cusTransMapper.insertCusTrans(cusTrans);

            // 4.4 更新订单状态（如：从"备料中"更新为"打样中"）
            // 说明：根据工序完成情况，自动更新订单状态，实现流程自动化
            // 作用：减少人工干预，提高生产效率
            traceOrdersMapper.updateTraceOrders(traceOrders);

        } else {
            // ========== 上链失败处理 ==========
            log.error("合约函数: {}, 订单ID: {}", functionName, cusProcessReport.getOrderId());
        }

        // ========== 返回结果 ==========
        // 说明：返回数据库插入结果（1=成功，0=失败）
        return success;
    }

    /**
     * 修改加工过程管理
     *
     * @param cusProcessReport 加工过程管理
     * @return 结果
     */
    @Override
    public int updateCusProcessReport(CusProcessReport cusProcessReport)
    {
        return cusProcessReportMapper.updateCusProcessReport(cusProcessReport);
    }

    /**
     * 批量删除加工过程管理
     * 
     * @param ids 需要删除的加工过程管理ID
     * @return 结果
     */
    @Override
    public int deleteCusProcessReportByIds(Integer[] ids)
    {
        return cusProcessReportMapper.deleteCusProcessReportByIds(ids);
    }

    /**
     * 删除加工过程管理信息
     * 
     * @param id 加工过程管理ID
     * @return 结果
     */
    @Override
    public int deleteCusProcessReportById(Integer id)
    {
        return cusProcessReportMapper.deleteCusProcessReportById(id);
    }

    @Override
    public List<CusProcessReport> selectCusProcessReportListByUserAndOrderId(String orderId, String operator) {
        return cusProcessReportMapper.selectByOrderIdAndOperator(orderId,operator);
    }

    @Override
    public int insertCusProcessReportByRawMaterialSupply(RawMaterialPurchase rawMaterialPurchase) {
        // 原料的批次号也是交易记录的
        String uuid = IdUtils.fastSimpleUUID();
        rawMaterialPurchase.setBatchNumber(uuid);

        ArrayList<Object> params = new ArrayList<>();
        params.add(rawMaterialPurchase.getOrderId());
        params.add(rawMaterialPurchase.getBatchNumber());
        params.add(rawMaterialPurchase.getMaterialType());
        params.add(rawMaterialPurchase.getMaterialSource());
        params.add(rawMaterialPurchase.getQuality());
        params.add(rawMaterialPurchase.getResult() + "," + rawMaterialPurchase.getImageUrl());
        params.add(rawMaterialPurchase.getPurchaseTime());

        SysUser user = tokenService.getLoginUser(ServletUtils.getRequest()).getUser();
        TraceOrders traceOrders = traceOrdersMapper.selectTraceOrdersById(rawMaterialPurchase.getOrderId());
        CusProcess cusProcess = cusProcessMapper.selectCusProcessByOrderIdAndName(rawMaterialPurchase.getOrderId(), "备料准备");
        if (cusProcess == null) {
            cusProcess = cusProcessMapper.selectCusProcessByOrderIdAndName(rawMaterialPurchase.getOrderId(), "备料准备");
        }
        // 更新区块交易同步到数据库交易记录表中
        JSONObject transaction = TraceWebaseHttpUrl
                .writeContract(user.getChainAccount(), "updateRawMaterialStatus", params);

        if (transaction != null) {
            String blockHash = transaction.getString("blockHash");
            Integer blockNumber = transaction.getInteger("blockNumber");
            CusTrans cusTrans = new CusTrans();
            // 上报数据的ID作为交易的主键
            cusTrans.setId(uuid);
            cusTrans.setType("原料采购");
            cusTrans.setTransHash(blockHash);
            cusTrans.setTransBlock(blockNumber);
            cusTrans.setTransStatus(TRANS_STATUS_ON_CHAIN);
            traceOrders.setStatus(OrderStatus.MATERIAL_PURCHASING.STATUS);


            // 采购出库原料
            WormVo wormVo = new WormVo();
            wormVo.setUserName(user.getUserName());
            wormVo.setWormId(generateBigIntegerId());
            wormVo.setWormName(traceOrders.getMaterial() +"-"+ rawMaterialPurchase.getMaterialType());
            wormVo.setWormType(rawMaterialPurchase.getMaterialType());
            wormVo.setFarmingPlace(rawMaterialPurchase.getMaterialSource());
            wormVo.setFarmerId(user.getUserId().toString());
            wormVo.setFeedType("进货-集体采购");
            wormVo.setStartDate(TimeStampFormatUtil.format(System.currentTimeMillis(),"yyyy-MM-dd HH:mm:ss"));
            wormVo.setHatchingPeriod("10天");
            wormVo.setMoltingPeriod("4-5天");
            wormVo.setHarvestDate(DateUtils.addDays(DateUtils.getNowDate(),30).toString());
            wormVo.setStatus(0);
            wormVo.setCreateTime(TimeStampFormatUtil.format(System.currentTimeMillis(),"yyyy-MM-dd HH:mm:ss"));
            // 添加原料并上链
            farmerService.saveCrops(wormVo);

            // 添加TraceTransportInfo
            TraceTransport traceTransport = new TraceTransport();
            traceTransport.setCropsId(wormVo.getWormId());
            traceTransport.setDriverId("lihong");
            traceTransport.setTime(TimeStampFormatUtil.format(System.currentTimeMillis(),"yyyy-MM-dd HH:mm:ss"));
            traceTransport.setFarmerNickName(user.getNickName());
            traceTransport.setFarmerUserName(user.getUserName());
            traceTransport.setFarmerTel(user.getPhonenumber());
            traceTransport.setFarmerDept(user.getDept().getDeptName());
            traceTransport.setFactoryId(user.getDeptId().intValue());
            traceTransport.setStatus(2);
            traceTransportMapper.insertSelective(traceTransport);

            traceTransport.setOutFactoryStatus(0);
            traceTransportMapper.updateByPrimaryKeySelective(traceTransport);

            // 同步工序状态
            if (cusProcess != null) {
                cusProcess.setRawStatus(1);
            }

            CusOrderTraceMap cusOrderTraceMap = new CusOrderTraceMap();
            cusOrderTraceMap.setOrderId(rawMaterialPurchase.getOrderId());
            cusOrderTraceMap.setTraceId(wormVo.getWormId());

            cusOrderTraceMapMapper.insertCusOrderTraceMap(cusOrderTraceMap);

            traceOrdersMapper.updateTraceOrders(traceOrders);
            if (cusProcess != null) {
                cusProcessMapper.updateCusProcess(cusProcess);
            }
            return cusTransMapper.insertCusTrans(cusTrans);
        } else {
            log.error("updateRawMaterialStatus操作交易失败");
            return 0;
        }
    }

    private JSONArray getProcessStatusByOrderId(String orderId, String funcName) {
        try {
            SysUser sysUser = tokenService.getLoginUser(ServletUtils.getRequest()).getUser();
            ArrayList<Object> funcParams = new ArrayList<>();
            funcParams.add(orderId);
            JSONArray res = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), funcName, funcParams);
            return res;
        } catch (Exception e) {
            return null;
        }
    }

    public static String generateBigIntegerId() {
        long timestamp = System.currentTimeMillis();
        Random random = new Random();
        // 生成一个较大的随机数，转为 BigInteger
        BigInteger randomBig = new BigInteger(64, random);
        // 结合时间戳等构造，这里简单相加示例（可更复杂组合）
        BigInteger result = new BigInteger(String.valueOf(timestamp)).add(randomBig);
        return result.toString();
    }

}
