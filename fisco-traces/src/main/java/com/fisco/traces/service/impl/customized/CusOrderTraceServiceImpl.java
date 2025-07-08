package com.fisco.traces.service.impl.customized;

import java.util.List;

import com.fisco.common.core.domain.entity.SysDept;
import com.fisco.common.utils.DateUtils;
import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.customized.CusOrderTraceMapper;
import com.fisco.traces.domain.customized.CusOrderTrace;
import com.fisco.traces.service.handle.customized.ICusOrderTraceService;

/**
 * 订单溯源Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-27
 */
@Service
public class CusOrderTraceServiceImpl implements ICusOrderTraceService 
{
    @Autowired
    private CusOrderTraceMapper cusOrderTraceMapper;
    @Autowired
    private TokenService tokenService;

    /**
     * 查询订单溯源
     * 
     * @param id 订单溯源ID
     * @return 订单溯源
     */
    @Override
    public CusOrderTrace selectCusOrderTraceById(Integer id)
    {
        return cusOrderTraceMapper.selectCusOrderTraceById(id);
    }

    /**
     * 查询订单溯源列表
     * 
     * @param cusOrderTrace 订单溯源
     * @return 订单溯源
     */
    @Override
    public List<CusOrderTrace> selectCusOrderTraceList(CusOrderTrace cusOrderTrace)
    {
        return cusOrderTraceMapper.selectCusOrderTraceList(cusOrderTrace);
    }

    /**
     * 新增订单溯源
     * 
     * @param cusOrderTrace 订单溯源
     * @return 结果
     */
    @Override
    public int insertCusOrderTrace(CusOrderTrace cusOrderTrace)
    {
        cusOrderTrace.setCreateTime(DateUtils.getNowDate());
        return cusOrderTraceMapper.insertCusOrderTrace(cusOrderTrace);
    }

    /**
     * 修改订单溯源
     * 
     * @param cusOrderTrace 订单溯源
     * @return 结果
     */
    @Override
    public int updateCusOrderTrace(CusOrderTrace cusOrderTrace)
    {
        return cusOrderTraceMapper.updateCusOrderTrace(cusOrderTrace);
    }

    /**
     * 批量删除订单溯源
     * 
     * @param ids 需要删除的订单溯源ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderTraceByIds(Integer[] ids)
    {
        return cusOrderTraceMapper.deleteCusOrderTraceByIds(ids);
    }

    /**
     * 删除订单溯源信息
     * 
     * @param id 订单溯源ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderTraceById(Integer id)
    {
        return cusOrderTraceMapper.deleteCusOrderTraceById(id);
    }

}
