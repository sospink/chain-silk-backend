package com.fisco.traces.mapper.customized;

import java.util.List;
import com.fisco.traces.domain.customized.CusOrderTrace;

/**
 * 订单溯源Mapper接口
 * 
 * @author fisco
 * @date 2025-05-27
 */
public interface CusOrderTraceMapper 
{
    /**
     * 查询订单溯源
     * 
     * @param id 订单溯源ID
     * @return 订单溯源
     */
    public CusOrderTrace selectCusOrderTraceById(Integer id);

    /**
     * 查询订单溯源列表
     * 
     * @param cusOrderTrace 订单溯源
     * @return 订单溯源集合
     */
    public List<CusOrderTrace> selectCusOrderTraceList(CusOrderTrace cusOrderTrace);

    /**
     * 新增订单溯源
     * 
     * @param cusOrderTrace 订单溯源
     * @return 结果
     */
    public int insertCusOrderTrace(CusOrderTrace cusOrderTrace);

    /**
     * 修改订单溯源
     * 
     * @param cusOrderTrace 订单溯源
     * @return 结果
     */
    public int updateCusOrderTrace(CusOrderTrace cusOrderTrace);

    /**
     * 删除订单溯源
     * 
     * @param id 订单溯源ID
     * @return 结果
     */
    public int deleteCusOrderTraceById(Integer id);

    /**
     * 批量删除订单溯源
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteCusOrderTraceByIds(Integer[] ids);



}
