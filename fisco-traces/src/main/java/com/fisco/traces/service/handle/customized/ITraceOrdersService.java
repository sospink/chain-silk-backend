package com.fisco.traces.service.handle.customized;

import java.util.HashMap;
import java.util.List;
import com.fisco.traces.domain.TraceOrders;

/**
 * ordersService接口
 * 
 * @author fisco
 * @date 2025-05-26
 */
public interface ITraceOrdersService 
{
    /**
     * 查询orders
     * 
     * @param orderId ordersID
     * @return orders
     */
    public TraceOrders selectTraceOrdersById(String orderId);

    /**
     * 查询orders列表
     * 
     * @param traceOrders orders
     * @return orders集合
     */
    public List<TraceOrders> selectTraceOrdersList(TraceOrders traceOrders);

    /**
     * 新增orders
     * 
     * @param traceOrders orders
     * @return 结果
     */
    public int insertTraceOrders(TraceOrders traceOrders);

    /**
     * 修改orders
     * 
     * @param traceOrders orders
     * @return 结果
     */
    public int updateTraceOrders(TraceOrders traceOrders);

    /**
     * 批量删除orders
     * 
     * @param orderIds 需要删除的ordersID
     * @return 结果
     */
    public int deleteTraceOrdersByIds(String[] orderIds);

    /**
     * 删除orders信息
     * 
     * @param orderId ordersID
     * @return 结果
     */
    public int deleteTraceOrdersById(String orderId);

    public List<TraceOrders> selectTraceOrdersByUserId(Integer userId);

    public List<TraceOrders> selectOrderListBySupplierName();

    HashMap<String,Object> selectSmartProductInfoByOrderId(String orderId);

    List<TraceOrders> selectTraceOrderListByUserId();

    TraceOrders getLatestOrder();
}
