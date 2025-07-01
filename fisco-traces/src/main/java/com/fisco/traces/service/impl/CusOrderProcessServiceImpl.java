package com.fisco.traces.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.CusOrderProcessMapper;
import com.fisco.traces.domain.CusOrderProcess;
import com.fisco.traces.service.ICusOrderProcessService;

/**
 * 订单工序分配Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-30
 */
@Service
public class CusOrderProcessServiceImpl implements ICusOrderProcessService 
{
    @Autowired
    private CusOrderProcessMapper cusOrderProcessMapper;

    /**
     * 查询订单工序分配
     * 
     * @param id 订单工序分配ID
     * @return 订单工序分配
     */
    @Override
    public CusOrderProcess selectCusOrderProcessById(Long id)
    {
        return cusOrderProcessMapper.selectCusOrderProcessById(id);
    }

    /**
     * 查询订单工序分配列表
     * 
     * @param cusOrderProcess 订单工序分配
     * @return 订单工序分配
     */
    @Override
    public List<CusOrderProcess> selectCusOrderProcessList(CusOrderProcess cusOrderProcess)
    {
        return cusOrderProcessMapper.selectCusOrderProcessList(cusOrderProcess);
    }

    /**
     * 新增订单工序分配
     * 
     * @param cusOrderProcess 订单工序分配
     * @return 结果
     */
    @Override
    public int insertCusOrderProcess(CusOrderProcess cusOrderProcess)
    {
        return cusOrderProcessMapper.insertCusOrderProcess(cusOrderProcess);
    }

    /**
     * 修改订单工序分配
     * 
     * @param cusOrderProcess 订单工序分配
     * @return 结果
     */
    @Override
    public int updateCusOrderProcess(CusOrderProcess cusOrderProcess)
    {
        return cusOrderProcessMapper.updateCusOrderProcess(cusOrderProcess);
    }

    /**
     * 批量删除订单工序分配
     * 
     * @param ids 需要删除的订单工序分配ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderProcessByIds(Long[] ids)
    {
        return cusOrderProcessMapper.deleteCusOrderProcessByIds(ids);
    }

    /**
     * 删除订单工序分配信息
     * 
     * @param id 订单工序分配ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderProcessById(Long id)
    {
        return cusOrderProcessMapper.deleteCusOrderProcessById(id);
    }

    @Override
    public CusOrderProcess getInfoByOrderId(String orderId) {
        return cusOrderProcessMapper.selectCusOrderProcessByOrderId(orderId);
    }
}
