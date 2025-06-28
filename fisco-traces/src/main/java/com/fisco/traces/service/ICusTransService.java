package com.fisco.traces.service;

import java.util.List;
import com.fisco.traces.domain.CusTrans;

/**
 * 区块链交易记录信息Service接口
 * 
 * @author fisco
 * @date 2025-06-11
 */
public interface ICusTransService 
{
    /**
     * 查询区块链交易记录信息
     * 
     * @param id 区块链交易记录信息ID
     * @return 区块链交易记录信息
     */
    public CusTrans selectCusTransById(String id);

    /**
     * 查询区块链交易记录信息列表
     * 
     * @param cusTrans 区块链交易记录信息
     * @return 区块链交易记录信息集合
     */
    public List<CusTrans> selectCusTransList(CusTrans cusTrans);

    /**
     * 新增区块链交易记录信息
     * 
     * @param cusTrans 区块链交易记录信息
     * @return 结果
     */
    public int insertCusTrans(CusTrans cusTrans);

    /**
     * 修改区块链交易记录信息
     * 
     * @param cusTrans 区块链交易记录信息
     * @return 结果
     */
    public int updateCusTrans(CusTrans cusTrans);

    /**
     * 批量删除区块链交易记录信息
     * 
     * @param ids 需要删除的区块链交易记录信息ID
     * @return 结果
     */
    public int deleteCusTransByIds(String[] ids);

    /**
     * 删除区块链交易记录信息信息
     * 
     * @param id 区块链交易记录信息ID
     * @return 结果
     */
    public int deleteCusTransById(String id);

    List<CusTrans> getOrderAllTrans(String id);
}
