package com.fisco.traces.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.fisco.common.core.domain.entity.SysDept;
import com.fisco.common.core.domain.model.LoginUser;
import com.fisco.common.utils.DateUtils;
import com.fisco.common.utils.ServletUtils;
import com.fisco.common.utils.uuid.IdUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.CusOrderProcess;
import com.fisco.traces.domain.customized.CusProcess;
import com.fisco.traces.domain.vo.SupplierProcessVo;
import com.fisco.traces.mapper.CusOrderProcessMapper;
import com.fisco.traces.mapper.SupplierProcessMapper;
import com.fisco.traces.mapper.customized.CusProcessMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.TraceOrdersMapper;
import com.fisco.traces.domain.TraceOrders;
import com.fisco.traces.service.handle.customized.ITraceOrdersService;

/**
 * ordersService业务层处理
 * 
 * @author fisco
 * @date 2025-05-26
 */
@Service
public class TraceOrdersServiceImpl implements ITraceOrdersService 
{
    @Autowired
    private TraceOrdersMapper traceOrdersMapper;


    @Autowired
    private TokenService tokenService;


    @Autowired
    private CusProcessMapper cusProcessMapper;

    @Autowired
    private CusOrderProcessMapper cusOrderProcessMapper;
    /**
     * 查询orders
     * 
     * @param orderId ordersID
     * @return orders
     */
    @Override
    public TraceOrders selectTraceOrdersById(String orderId)
    {
        return traceOrdersMapper.selectTraceOrdersById(orderId);
    }

    /**
     * 查询orders列表
     * 
     * @param traceOrders orders
     * @return orders
     */
    @Override
    public List<TraceOrders> selectTraceOrdersList(TraceOrders traceOrders)
    {
        return traceOrdersMapper.selectTraceOrdersList(traceOrders);
    }

    /**
     * 新增orders
     * 
     * @param traceOrders orders
     * @return 结果
     */
    @Override
    public int insertTraceOrders(TraceOrders traceOrders)
    {
        traceOrders.setCreateTime(DateUtils.getNowDate());
        traceOrders.setOrderId(IdUtils.simpleUUID());
        return traceOrdersMapper.insertTraceOrders(traceOrders);
    }

    /**
     * 修改orders
     * 
     * @param traceOrders orders
     * @return 结果
     */
    @Override
    public int updateTraceOrders(TraceOrders traceOrders)
    {
        return traceOrdersMapper.updateTraceOrders(traceOrders);
    }

    /**
     * 批量删除orders
     * 
     * @param orderIds 需要删除的ordersID
     * @return 结果
     */
    @Override
    public int deleteTraceOrdersByIds(String[] orderIds)
    {
        return traceOrdersMapper.deleteTraceOrdersByIds(orderIds);
    }

    /**
     * 删除orders信息
     * 
     * @param orderId ordersID
     * @return 结果
     */
    @Override
    public int deleteTraceOrdersById(String orderId)
    {
        return traceOrdersMapper.deleteTraceOrdersById(orderId);
    }

    @Override
    public List<TraceOrders> selectTraceOrdersByUserId(Integer userId) {
        return traceOrdersMapper.selectTraceOrdersByUserId(userId);
    }

    @Override
    public List<TraceOrders> selectOrderListBySupplierName() {
        // 查询当前用户登录的部门名称
        LoginUser loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
        String deptName = loginUser.getUser().getDept().getDeptName();

        // 根据部门名称查询订单信息列表
        CusProcess cusProcess = new CusProcess();
        cusProcess.setSupplier(deptName);
        List<CusProcess> cusProcessList = cusProcessMapper.selectCusProcessList(cusProcess);

        List<TraceOrders> traceOrdersList = new ArrayList<>();
        for (CusProcess process : cusProcessList) {
            TraceOrders traceOrders = traceOrdersMapper.selectTraceOrdersById(process.getOrderId());
            traceOrdersList.add(traceOrders);
        }
        if (traceOrdersList.isEmpty()) {
            // 是零售商
            traceOrdersList = traceOrdersMapper.selectTraceOrdersByDept(deptName);
            return traceOrdersList;
        }
        return traceOrdersList;
    }

    @Override
    public HashMap<String, Object> selectSmartProductInfoByOrderId(String orderId) {
        // 查询订单溯源信息
        TraceOrders traceOrder = traceOrdersMapper.selectTraceOrdersById(orderId);

        // 查询订单的所有工序溯源
        CusProcess cusProcess = new CusProcess();
        cusProcess.setOrderId(orderId);
        List<CusProcess> cusProcesses = cusProcessMapper.selectCusProcessList(cusProcess);

        // 查询订单的工序匹配溯源信息
        CusOrderProcess cusOrderProcess = cusOrderProcessMapper.selectCusOrderProcessByOrderId(orderId);
        List<SupplierProcessVo> supplierProcessVoList = JSON.parseObject(
                cusOrderProcess.getProcessAllocation(),
                new TypeReference<List<SupplierProcessVo>>() {}
        );

        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("TraceOrder",traceOrder);
        hashMap.put("SupplierProcessVoList",supplierProcessVoList);

        for (CusProcess process : cusProcesses) {
            if (process.getProcessName().equals("原料准备")) {
                hashMap.put("RawMaterialProcess",process);
            }else if (process.getProcessName().equals("织造")) {
                hashMap.put("WeavingProcess",process);
            }else if (process.getProcessName().equals("印染")) {
                hashMap.put("PrintProcess",process);
            }else if (process.getProcessName().equals("缝制")) {
                hashMap.put("SeamProcess",process);
            }else if (process.getProcessName().equals("包装")) {
                hashMap.put("PackageProcess",process);
            }
        }
        return hashMap;
    }

    @Override
    public List<TraceOrders> selectTraceOrderListByUserId() {
        Long userId = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getUserId();
        List<TraceOrders> traceOrdersList = traceOrdersMapper.selectTraceOrderListByUserId(userId);
        return traceOrdersList;
    }

    @Override
    public TraceOrders getLatestOrder() {
        SysDept dept = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getDept();
        String deptName = dept.getDeptName();
        Integer deptId = Math.toIntExact(dept.getDeptId());
        if (deptId == 137 || deptId == 112 || deptId == 125) {
            return new TraceOrders();
        }
        TraceOrders traceOrder = traceOrdersMapper.getLatestOrder();
        // 添加空值检查，避免空指针异常
        if (traceOrder == null) {
            return new TraceOrders();
        }
        
        String orderId = traceOrder.getOrderId();
        // 添加orderId的空值检查
        if (orderId == null || orderId.isEmpty()) {
            return new TraceOrders();
        }

        List<CusProcess> cusProcesses = cusProcessMapper.selectCusProcessByOrderIdAndSupplier(orderId, deptName);
        if (cusProcesses == null || cusProcesses.isEmpty()) {
            return new TraceOrders();
        }
        return traceOrder;
    }
}
