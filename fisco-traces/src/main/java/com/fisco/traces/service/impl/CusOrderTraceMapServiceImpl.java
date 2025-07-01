package com.fisco.traces.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.CusOrderTraceMapMapper;
import com.fisco.traces.domain.CusOrderTraceMap;
import com.fisco.traces.service.ICusOrderTraceMapService;

/**
 * 订单溯源关系Service业务层处理
 * 
 * @author fisco
 * @date 2025-06-30
 */
@Service
public class CusOrderTraceMapServiceImpl implements ICusOrderTraceMapService 
{
    @Autowired
    private CusOrderTraceMapMapper cusOrderTraceMapMapper;

    /**
     * 查询订单溯源关系
     * 
     * @param id 订单溯源关系ID
     * @return 订单溯源关系
     */
    @Override
    public CusOrderTraceMap selectCusOrderTraceMapById(Integer id)
    {
        return cusOrderTraceMapMapper.selectCusOrderTraceMapById(id);
    }

    /**
     * 查询订单溯源关系列表
     * 
     * @param cusOrderTraceMap 订单溯源关系
     * @return 订单溯源关系
     */
    @Override
    public List<CusOrderTraceMap> selectCusOrderTraceMapList(CusOrderTraceMap cusOrderTraceMap)
    {
        return cusOrderTraceMapMapper.selectCusOrderTraceMapList(cusOrderTraceMap);
    }

    /**
     * 新增订单溯源关系
     * 
     * @param cusOrderTraceMap 订单溯源关系
     * @return 结果
     */
    @Override
    public int insertCusOrderTraceMap(CusOrderTraceMap cusOrderTraceMap)
    {
        return cusOrderTraceMapMapper.insertCusOrderTraceMap(cusOrderTraceMap);
    }

    /**
     * 修改订单溯源关系
     * 
     * @param cusOrderTraceMap 订单溯源关系
     * @return 结果
     */
    @Override
    public int updateCusOrderTraceMap(CusOrderTraceMap cusOrderTraceMap)
    {
        return cusOrderTraceMapMapper.updateCusOrderTraceMap(cusOrderTraceMap);
    }

    /**
     * 批量删除订单溯源关系
     * 
     * @param ids 需要删除的订单溯源关系ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderTraceMapByIds(Integer[] ids)
    {
        return cusOrderTraceMapMapper.deleteCusOrderTraceMapByIds(ids);
    }

    /**
     * 删除订单溯源关系信息
     * 
     * @param id 订单溯源关系ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderTraceMapById(Integer id)
    {
        return cusOrderTraceMapMapper.deleteCusOrderTraceMapById(id);
    }
}
