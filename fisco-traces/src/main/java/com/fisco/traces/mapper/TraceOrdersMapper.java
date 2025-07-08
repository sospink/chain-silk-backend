package com.fisco.traces.mapper;

import java.util.List;
import com.fisco.traces.domain.TraceOrders;
import com.fisco.traces.domain.vo.OrderNewVo;

/**
 * ordersMapper接口
 * 
 * @author fisco
 * @date 2025-05-26
 */
public interface TraceOrdersMapper 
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
     * 删除orders
     * 
     * @param orderId ordersID
     * @return 结果
     */
    public int deleteTraceOrdersById(String orderId);

    /**
     * 批量删除orders
     * 
     * @param orderIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteTraceOrdersByIds(String[] orderIds);

    public List<TraceOrders> selectTraceOrdersByUserId(Integer userId);

    List<TraceOrders> selectTraceOrdersByDept(String deptName);

    List<TraceOrders> selectTraceOrderListByUserId(Long userId);

    Integer selectOrderTotal();

    Integer selectOrderOverTotal();

    Integer selectOrderNotOverTotal();

    List<TraceOrders> selectTraceOrdersListNew();

    TraceOrders getLatestOrder();
}
