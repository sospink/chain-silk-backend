package com.fisco.traces.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.CusTransMapper;
import com.fisco.traces.domain.CusTrans;
import com.fisco.traces.service.ICusTransService;

/**
 * 区块链交易记录信息Service业务层处理
 * 
 * @author fisco
 * @date 2025-06-11
 */
@Service
public class CusTransServiceImpl implements ICusTransService 
{
    @Autowired
    private CusTransMapper cusTransMapper;

    /**
     * 查询区块链交易记录信息
     * 
     * @param id 区块链交易记录信息ID
     * @return 区块链交易记录信息
     */
    @Override
    public CusTrans selectCusTransById(String id)
    {
        return cusTransMapper.selectCusTransById(id);
    }

    /**
     * 查询区块链交易记录信息列表
     * 
     * @param cusTrans 区块链交易记录信息
     * @return 区块链交易记录信息
     */
    @Override
    public List<CusTrans> selectCusTransList(CusTrans cusTrans)
    {
        return cusTransMapper.selectCusTransList(cusTrans);
    }

    /**
     * 新增区块链交易记录信息
     * 
     * @param cusTrans 区块链交易记录信息
     * @return 结果
     */
    @Override
    public int insertCusTrans(CusTrans cusTrans)
    {
        return cusTransMapper.insertCusTrans(cusTrans);
    }

    /**
     * 修改区块链交易记录信息
     * 
     * @param cusTrans 区块链交易记录信息
     * @return 结果
     */
    @Override
    public int updateCusTrans(CusTrans cusTrans)
    {
        return cusTransMapper.updateCusTrans(cusTrans);
    }

    /**
     * 批量删除区块链交易记录信息
     * 
     * @param ids 需要删除的区块链交易记录信息ID
     * @return 结果
     */
    @Override
    public int deleteCusTransByIds(String[] ids)
    {
        return cusTransMapper.deleteCusTransByIds(ids);
    }

    /**
     * 删除区块链交易记录信息信息
     * 
     * @param id 区块链交易记录信息ID
     * @return 结果
     */
    @Override
    public int deleteCusTransById(String id)
    {
        return cusTransMapper.deleteCusTransById(id);
    }
}
