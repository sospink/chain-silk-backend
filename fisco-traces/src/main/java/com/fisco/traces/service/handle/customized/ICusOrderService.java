package com.fisco.traces.service.handle.customized;

import java.util.HashMap;
import java.util.List;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.domain.CusProduct;
import com.fisco.traces.domain.OrderRequestParams;
import com.fisco.traces.domain.customized.CusOrder;
import com.fisco.traces.domain.TraceOrders;
import com.fisco.traces.domain.vo.SupplierProcessVo;

/**
 * 定制订单Service接口
 * 
 * @author fisco
 * @date 2025-05-27
 */
public interface ICusOrderService 
{
    /**
     * 查询定制订单
     * 
     * @param id 定制订单ID
     * @return 定制订单
     */
    public CusOrder selectCusOrderById(Integer id);

    /**
     * 查询定制订单列表
     * 
     * @param cusOrder 定制订单
     * @return 定制订单集合
     */
    public List<CusOrder> selectCusOrderList(CusOrder cusOrder);

    /**
     * 新增定制订单
     *
     * @param orderRequestParams 定制订单
     * @return 结果
     */
    public HashMap<String, Object> insertCusOrder(OrderRequestParams orderRequestParams);

    /**
     * 修改定制订单
     * 
     * @param cusOrder 定制订单
     * @return 结果
     */
    public int updateCusOrder(CusOrder cusOrder);

    /**
     * 批量删除定制订单
     * 
     * @param ids 需要删除的定制订单ID
     * @return 结果
     */
    public int deleteCusOrderByIds(Integer[] ids);

    /**
     * 删除定制订单信息
     * 
     * @param id 定制订单ID
     * @return 结果
     */
    public int deleteCusOrderById(Integer id);

    public List<SupplierProcessVo> selectOrderProcessList(String orderId);

    HashMap<String, Object> insertCusOrderByBuyGenerate(CusProduct cusProduct);

    Integer getOrderStatus(String orderId);
}
