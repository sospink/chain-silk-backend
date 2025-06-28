package com.fisco.traces.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.customized.CusProcess;
import com.fisco.traces.mapper.customized.CusProcessMapper;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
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


    @Autowired
    private CusProcessMapper cusProcessMapper;
    @Autowired
    private TokenService tokenService;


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

    @Override
    public List<CusTrans> getOrderAllTrans(String id) {

        SysUser sysUser = tokenService.getLoginUser(ServletUtils.getRequest()).getUser();
        // 查询订单的所有工序
        CusProcess cusProcess = new CusProcess();
        cusProcess.setOrderId(id);
        List<CusProcess> cusProcesses = cusProcessMapper.selectCusProcessList(cusProcess);

        ArrayList<String> orderId = new ArrayList<>();
        orderId.add(id);
        // 单独查询订单的合约地址
        JSONArray contractAddress = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "queryOrderContractAddress", orderId);
        String orderAddress = contractAddress.get(0).toString();
        CusTrans orderTransaction = cusTransMapper.selectCusTransById(orderAddress);

        // 根据所有的工序查询交易信息
        ArrayList<CusTrans> cusTrans = new ArrayList<>();
        cusProcesses.forEach(process -> {
            String processContractAddress = process.getContractAddress();
            CusTrans transaction = cusTransMapper.selectCusTransById(processContractAddress);
            cusTrans.add(transaction);
        });
        cusTrans.add(orderTransaction);
        // 查询订单溯源
        return cusTrans;
    }
}
