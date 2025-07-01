package com.fisco.traces.service;

import java.util.List;
import com.fisco.traces.domain.CusOrderTraceMap;

/**
 * 订单溯源关系Service接口
 * 
 * @author fisco
 * @date 2025-06-30
 */
public interface ICusOrderTraceMapService 
{
    /**
     * 查询订单溯源关系
     * 
     * @param id 订单溯源关系ID
     * @return 订单溯源关系
     */
    public CusOrderTraceMap selectCusOrderTraceMapById(Integer id);

    /**
     * 查询订单溯源关系列表
     * 
     * @param cusOrderTraceMap 订单溯源关系
     * @return 订单溯源关系集合
     */
    public List<CusOrderTraceMap> selectCusOrderTraceMapList(CusOrderTraceMap cusOrderTraceMap);

    /**
     * 新增订单溯源关系
     * 
     * @param cusOrderTraceMap 订单溯源关系
     * @return 结果
     */
    public int insertCusOrderTraceMap(CusOrderTraceMap cusOrderTraceMap);

    /**
     * 修改订单溯源关系
     * 
     * @param cusOrderTraceMap 订单溯源关系
     * @return 结果
     */
    public int updateCusOrderTraceMap(CusOrderTraceMap cusOrderTraceMap);

    /**
     * 批量删除订单溯源关系
     * 
     * @param ids 需要删除的订单溯源关系ID
     * @return 结果
     */
    public int deleteCusOrderTraceMapByIds(Integer[] ids);

    /**
     * 删除订单溯源关系信息
     * 
     * @param id 订单溯源关系ID
     * @return 结果
     */
    public int deleteCusOrderTraceMapById(Integer id);
}
