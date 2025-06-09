package com.fisco.traces.service.impl.customized;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.common.utils.DateUtils;
import com.fisco.common.utils.uuid.IdUtils;
import com.fisco.system.mapper.SysUserMapper;
import com.fisco.traces.domain.*;
import com.fisco.traces.domain.customized.*;
import com.fisco.traces.domain.vo.SupplierProcessVo;
import com.fisco.traces.mapper.*;
import com.fisco.traces.mapper.customized.*;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;
import com.fisco.traces.service.handle.customized.ICusOrderService;

/**
 * 定制订单Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-27
 */
@Service
public class CusOrderServiceImpl implements ICusOrderService 
{
    private static final Logger log = LoggerFactory.getLogger(CusOrderServiceImpl.class);
    @Autowired
    private CusOrderMapper cusOrderMapper;


    @Autowired
    private SysUserMapper sysUserMapper;

    // 工艺
    @Autowired
    private CusCraftMapper cusCraftMapper;

    // 材质
    @Autowired
    private CusMaterialMapper cusMaterialMapper;

    // 图案
    @Autowired
    private CusPatternMapper cusPatternMapper;

    // 生成订单
    @Autowired
    private TraceOrdersMapper traceOrdersMapper;


    @Autowired
    private OrderProcessMapper orderProcessMapper;

    @Autowired
    private CusOrderProcessMapper cusOrderProcessMapper;

    @Autowired
    private CusProcessMapper cusProcessMapper;
    /**
     * 查询定制订单
     * 
     * @param id 定制订单ID
     * @return 定制订单
     */
    @Override
    public CusOrder selectCusOrderById(Integer id)
    {
        return cusOrderMapper.selectCusOrderById(id);
    }

    /**
     * 查询定制订单列表
     * 
     * @param cusOrder 定制订单
     * @return 定制订单
     */
    @Override
    public List<CusOrder> selectCusOrderList(CusOrder cusOrder)
    {
        return cusOrderMapper.selectCusOrderList(cusOrder);
    }

    /**
     * 新增定制订单
     *
     * @param cusOrder 定制订单
     * @return 结果
     */
    @Override
    public HashMap<String, Object> insertCusOrder(CusOrder cusOrder)
    {

        // 查询工艺
        CusCraft cusCraft = cusCraftMapper.selectCusCraftById(cusOrder.getCraftId());
        // 查询图案
        CusPattern cusPattern = cusPatternMapper.selectCusPatternById(cusOrder.getPatternId());
        // 查询材质
        CusMaterial cusMaterial = cusMaterialMapper.selectCusMaterialById(cusOrder.getMaterialId());

        // 生成用户订单
        TraceOrders traceOrders = new TraceOrders();
        traceOrders.setColor("绿色");
        traceOrders.setCraft(cusCraft.getName());
        traceOrders.setMaterial(cusMaterial.getName());
        traceOrders.setPattern(cusPattern.getImageUrl());
        traceOrders.setSize(cusOrder.getCustomLength().toString() + " " + cusOrder.getCustomWidth().toString());
        traceOrders.setQuantity(1L);
        traceOrders.setProductPrice(cusOrder.getTotalPrice());
        traceOrders.setProductName("高档丝绸面料旗袍");
        traceOrders.setUserId(Long.valueOf(cusOrder.getUserId()));
        traceOrders.setOrderId(IdUtils.simpleUUID());
        traceOrders.setCreateTime(DateUtils.getNowDate());

        // 部署订单合约
        List funcParams = new ArrayList<>();
        funcParams.add(traceOrders.getOrderId());
        funcParams.add(traceOrders.getColor());
        funcParams.add(traceOrders.getSize());
        funcParams.add(traceOrders.getProductName());
        funcParams.add(traceOrders.getMaterial());
        funcParams.add(traceOrders.getCraft());
        funcParams.add(traceOrders.getCreateTime());
        funcParams.add(traceOrders.getProductPrice());
        funcParams.add(traceOrders.getPattern());
        funcParams.add(traceOrders.getQuantity());

        // 调用合约
        SysUser sysUser = sysUserMapper.selectUserById(Long.valueOf(cusOrder.getUserId()));
        JSONObject res = TraceWebaseHttpUrl.writeContract(sysUser.getChainAccount(), "createOrder", funcParams);
        if (res == null) {
            log.info("createOrder合约接口创建订单失败，信息上链失败");
        }
        List _orderId = new ArrayList<>();
        _orderId.add(traceOrders.getOrderId());
        JSONArray contractAddress = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "queryOrderContractAddress", _orderId);
        traceOrders.setContractAddress(contractAddress.get(0).toString());

        traceOrdersMapper.insertTraceOrders(traceOrders);
        cusOrder.setCreateTime(DateUtils.getNowDate());
        cusOrderMapper.insertCusOrder(cusOrder);


        // 查询当前的五个工序指派
        List<SupplierProcessVo> supplierProcessVoList = orderProcessMapper.selectOptimalSuppliers();
        CusOrderProcess cusOrderProcess = new CusOrderProcess();
        cusOrderProcess.setOrderId(traceOrders.getOrderId());
        cusOrderProcess.setProcessAllocation(JSONObject.toJSONString(supplierProcessVoList));
        cusOrderProcessMapper.insertCusOrderProcess(cusOrderProcess);

        // 添加当前的订单和对应的五个工序指派
        // 纺织
        List WeavingParams = new ArrayList<>();
        WeavingParams.add(traceOrders.getOrderId());
        WeavingParams.add("纺织");
        WeavingParams.add(cusMaterial.getName());
        WeavingParams.add("使用自动织机进行织造");
        WeavingParams.add(traceOrders.getProductName());
        WeavingParams.add(DateUtils.getNowDate().toString());


        JSONObject WeavingTrans = TraceWebaseHttpUrl
                .writeContract(sysUser.getChainAccount(), "createWeaving", WeavingParams);
        if (WeavingTrans == null) {
            log.info("createWeaving接口调用失败，信息上链失败");
        }

        CusProcess WeavingProcess = new CusProcess();
        WeavingProcess.setProcessId(IdUtils.simpleUUID());
        WeavingProcess.setOrderId(traceOrders.getOrderId());
        WeavingProcess.setProcessName("纺织");
        WeavingProcess.setDescription("使用自动织机进行织造");
        WeavingProcess.setDuration(supplierProcessVoList.get(1).getProductionCycle().toString() + "天");
        WeavingProcess.setStartTime(DateUtils.getNowDate());
        WeavingProcess.setSupplier(supplierProcessVoList.get(1).getSupplierName());
        WeavingProcess.setOverTime(DateUtils.addDays(DateUtils.getNowDate(), supplierProcessVoList.get(1).getProductionCycle()));


        // 印染
        List PrintdyeingParams = new ArrayList<>();
        PrintdyeingParams.add(traceOrders.getOrderId());
        PrintdyeingParams.add("印染");
        PrintdyeingParams.add(traceOrders.getColor());
        PrintdyeingParams.add(cusPattern.getName());
        PrintdyeingParams.add("按照规格进行染色处理");
        PrintdyeingParams.add(traceOrders.getProductName());
        PrintdyeingParams.add(DateUtils.getNowDate().toString());


        JSONObject PrintdyeingTrans = TraceWebaseHttpUrl
                .writeContract(sysUser.getChainAccount(), "createPrintdyeing", PrintdyeingParams);
        if (PrintdyeingTrans == null) {
            log.info("createPrintdyeing接口调用失败，信息上链失败");
        }

        CusProcess PrintProcess = new CusProcess();
        PrintProcess.setProcessId(IdUtils.simpleUUID());
        PrintProcess.setOrderId(traceOrders.getOrderId());
        PrintProcess.setProcessName("印染");
        PrintProcess.setDescription("按照规格进行染色处理");
        PrintProcess.setDuration(supplierProcessVoList.get(2).getProductionCycle().toString() + "天");
        PrintProcess.setStartTime(DateUtils.getNowDate());
        PrintProcess.setSupplier(supplierProcessVoList.get(2).getSupplierName());
        PrintProcess.setOverTime(DateUtils.addDays(DateUtils.getNowDate(), supplierProcessVoList.get(2).getProductionCycle()));


        // 缝制
        List SeamParams = new ArrayList<>();
        SeamParams.add(traceOrders.getOrderId());
        SeamParams.add("缝制");
        SeamParams.add(traceOrders.getSize());
        SeamParams.add("面料整理和质量检查");
        SeamParams.add(traceOrders.getProductName());
        SeamParams.add(DateUtils.getNowDate().toString());

        JSONObject SeamTrans = TraceWebaseHttpUrl
                .writeContract(sysUser.getChainAccount(), "createSeam", SeamParams);
        if (SeamTrans == null) {
            log.info("createSeam接口调用失败，信息上链失败");
        }

        CusProcess SeamProcess = new CusProcess();
        SeamProcess.setProcessId(IdUtils.simpleUUID());
        SeamProcess.setOrderId(traceOrders.getOrderId());
        SeamProcess.setProcessName("缝制");
        SeamProcess.setDescription("面料整理和质量检查");
        SeamProcess.setDuration(supplierProcessVoList.get(3).getProductionCycle().toString() + "天");
        SeamProcess.setStartTime(DateUtils.getNowDate());
        SeamProcess.setSupplier(supplierProcessVoList.get(3).getSupplierName());
        SeamProcess.setOverTime(DateUtils.addDays(DateUtils.getNowDate(), supplierProcessVoList.get(3).getProductionCycle()));


        // 包装
        List PackageParams = new ArrayList<>();
        PackageParams.add(traceOrders.getOrderId());
        PackageParams.add("包装");
        PackageParams.add("瓦楞纸箱");
        PackageParams.add(IdUtils.randomUUID());
        PackageParams.add("按照标准进行包装");
        PackageParams.add(traceOrders.getProductName());
        PackageParams.add(DateUtils.getNowDate().toString());

        JSONObject PackageTrans = TraceWebaseHttpUrl
                .writeContract(sysUser.getChainAccount(), "createPackag", PackageParams);
        if (PackageTrans == null) {
            log.info("createPackag接口调用失败，信息上链失败");
        }

        CusProcess PackageProcess = new CusProcess();
        PackageProcess.setProcessId(IdUtils.simpleUUID());
        PackageProcess.setOrderId(traceOrders.getOrderId());
        PackageProcess.setProcessName("包装");
        PackageProcess.setDescription("按照标准进行包装");
        PackageProcess.setDuration(supplierProcessVoList.get(4).getProductionCycle().toString() + "天");
        PackageProcess.setStartTime(DateUtils.getNowDate());
        PackageProcess.setSupplier(supplierProcessVoList.get(4).getSupplierName());
        PackageProcess.setOverTime(DateUtils.addDays(DateUtils.getNowDate(), supplierProcessVoList.get(4).getProductionCycle()));


        // 获取合约地址
        List queryParams = new ArrayList<>();
        queryParams.add(traceOrders.getOrderId());
        JSONArray processAddressList = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "getProcessAddress", queryParams);
        WeavingProcess.setContractAddress(processAddressList.get(0).toString());
        PrintProcess.setContractAddress(processAddressList.get(1).toString());
        SeamProcess.setContractAddress(processAddressList.get(2).toString());
        PackageProcess.setContractAddress(processAddressList.get(3).toString());

        cusProcessMapper.insertCusProcess(WeavingProcess);
        cusProcessMapper.insertCusProcess(PrintProcess);
        cusProcessMapper.insertCusProcess(SeamProcess);
        cusProcessMapper.insertCusProcess(PackageProcess);


        HashMap<String, Object> result = new HashMap<>();
        result.put("TraceOrder",traceOrders);
        result.put("SupplierProcessVoList",supplierProcessVoList);
        result.put("WeavingProcess",WeavingProcess);
        result.put("PrintProcess",PrintProcess);
        result.put("SeamProcess",SeamProcess);
        result.put("PackageProcess",PackageProcess);
        return result;
    }

    /**
     * 修改定制订单
     * 
     * @param cusOrder 定制订单
     * @return 结果
     */
    @Override
    public int updateCusOrder(CusOrder cusOrder)
    {
        cusOrder.setUpdateTime(DateUtils.getNowDate());
        return cusOrderMapper.updateCusOrder(cusOrder);
    }

    /**
     * 批量删除定制订单
     * 
     * @param ids 需要删除的定制订单ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderByIds(Integer[] ids)
    {
        return cusOrderMapper.deleteCusOrderByIds(ids);
    }


    /**
     * 删除定制订单信息
     *
     * @param id 定制订单ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderById(Integer id)
    {
        return cusOrderMapper.deleteCusOrderById(id);
    }

    /**
     * 根据订单ID获取当前的五个工序指派
     *
     * @param orderId 订单ID
     * @return 结果
     * */
    @Override
    public List<SupplierProcessVo> selectOrderProcessList(String orderId) {
        List<SupplierProcessVo> supplierProcessVos = orderProcessMapper.selectOptimalSuppliers();
        return supplierProcessVos;
    }

}
