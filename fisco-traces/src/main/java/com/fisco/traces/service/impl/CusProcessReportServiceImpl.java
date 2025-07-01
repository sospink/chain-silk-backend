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
            if (processName.equals("织造")) {
                // 查询原材料的加工过程是否已经完成
                JSONArray getRawMaterialDetails = getProcessStatusByOrderId(orderId, "getRawMaterialDetails");
                System.out.println(getRawMaterialDetails.getString(7));
                if (getRawMaterialDetails == null || !getRawMaterialDetails.getString(7).equals("已完成")) {
                    log.info("原材料阶段未完成，无法上报织造工序，订单ID: " + orderId);
                    return 0;
                }
                functionName = "updateWeavingStatus";
                traceOrders.setStatus(OrderStatus.WEAVING.STATUS);
                cusProcess.setWeavingStatus(1);
            } else if (processName.equals("印染")) {
                // 查询织造的加工过程是否已经完成
                JSONArray getWeavingDetails = getProcessStatusByOrderId(orderId, "getWeavingDetails");
                if (getWeavingDetails == null || !getWeavingDetails.getString(5).equals("已完成")) {
                    log.info("织造阶段未完成，无法上报印染工序，订单ID: " + orderId);
                    return 0;
                }
                functionName = "updatePrintDyeingStatus";
                traceOrders.setStatus(OrderStatus.DYEING.STATUS);
                cusProcess.setPrintStatus(1);
            } else if (processName.equals("缝制")) {
                JSONArray getPrintDyeingDetails = getProcessStatusByOrderId(orderId, "getPrintDyeingDetails");
                if (getPrintDyeingDetails == null || !getPrintDyeingDetails.getString(6).equals("已完成")) {
                    log.info("印染阶段未完成，无法上报缝制工序，订单ID: " + orderId);
                    return 0;
                }
                functionName = "updateSeamStatus";
                traceOrders.setStatus(OrderStatus.SEWING.STATUS);
                cusProcess.setSeamStatus(1);
            } else if (processName.equals("包装")) {
                JSONArray getSeamDetails = getProcessStatusByOrderId(orderId, "getSeamDetails");
                if (getSeamDetails == null || !getSeamDetails.getString(5).equals("已完成")) {
                    log.info("缝制阶段未完成，无法上报包装工序，订单ID: " + orderId);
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
        cusProcessMapper.updateCusProcess(cusProcess);
        
        // 生成唯一ID
        cusProcessReport.setId(IdUtils.randomUUID());
        int success = cusProcessReportMapper.insertCusProcessReport(cusProcessReport);
        
        // 更新区块交易同步到数据库交易记录表中
        JSONObject transaction = TraceWebaseHttpUrl
                .writeContract(user.getChainAccount(), functionName, params);
        if (transaction != null) {
            String blockHash = transaction.getString("blockHash");
            Integer blockNumber = transaction.getInteger("blockNumber");
            CusTrans cusTrans = new CusTrans();
            // 上报数据的ID作为交易的主键
            cusTrans.setId(cusProcessReport.getId());
            cusTrans.setType("工序上报");
            cusTrans.setTransHash(blockHash);
            cusTrans.setTransBlock(blockNumber);
            cusTrans.setTransStatus("已上链");
            cusTransMapper.insertCusTrans(cusTrans);
            traceOrdersMapper.updateTraceOrders(traceOrders);
        } else {
            log.error(functionName + "操作交易失败");
        }
        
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
        CusProcess cusProcess = cusProcessMapper.selectCusProcessByOrderIdAndName(rawMaterialPurchase.getOrderId(), "原料准备");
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
            cusTrans.setTransStatus("已上链");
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
            cusProcess.setRawStatus(1);

            CusOrderTraceMap cusOrderTraceMap = new CusOrderTraceMap();
            cusOrderTraceMap.setOrderId(rawMaterialPurchase.getOrderId());
            cusOrderTraceMap.setTraceId(wormVo.getWormId());

            cusOrderTraceMapMapper.insertCusOrderTraceMap(cusOrderTraceMap);

            traceOrdersMapper.updateTraceOrders(traceOrders);
            cusProcessMapper.updateCusProcess(cusProcess);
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
