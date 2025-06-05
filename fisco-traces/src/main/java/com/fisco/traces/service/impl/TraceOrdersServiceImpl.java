package com.fisco.traces.service.impl;

import java.util.List;

import com.fisco.common.utils.DateUtils;
import com.fisco.common.utils.uuid.IdUtils;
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
}
