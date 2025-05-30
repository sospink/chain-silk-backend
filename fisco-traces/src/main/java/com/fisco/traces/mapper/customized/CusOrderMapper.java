package com.fisco.traces.mapper.customized;

import java.util.List;
import com.fisco.traces.domain.customized.CusOrder;

/**
 * 定制订单Mapper接口
 * 
 * @author fisco
 * @date 2025-05-27
 */
public interface CusOrderMapper 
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
     * @param cusOrder 定制订单
     * @return 结果
     */
    public int insertCusOrder(CusOrder cusOrder);

    /**
     * 修改定制订单
     * 
     * @param cusOrder 定制订单
     * @return 结果
     */
    public int updateCusOrder(CusOrder cusOrder);

    /**
     * 删除定制订单
     * 
     * @param id 定制订单ID
     * @return 结果
     */
    public int deleteCusOrderById(Integer id);

    /**
     * 批量删除定制订单
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteCusOrderByIds(Integer[] ids);
}
