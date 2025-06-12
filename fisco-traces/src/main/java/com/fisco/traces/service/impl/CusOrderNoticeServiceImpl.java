package com.fisco.traces.service.impl;

import java.util.HashMap;
import java.util.List;

import com.fisco.common.core.domain.model.LoginUser;
import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.CusOrderNoticeMapper;
import com.fisco.traces.domain.CusOrderNotice;
import com.fisco.traces.service.ICusOrderNoticeService;

/**
 * 订单通知Service业务层处理
 * 
 * @author fisco
 * @date 2025-06-11
 */
@Service
public class CusOrderNoticeServiceImpl implements ICusOrderNoticeService 
{
    @Autowired
    private CusOrderNoticeMapper cusOrderNoticeMapper;


    @Autowired
    private TokenService tokenService;
    /**
     * 查询订单通知
     * 
     * @param id 订单通知ID
     * @return 订单通知
     */
    @Override
    public CusOrderNotice selectCusOrderNoticeById(Integer id)
    {
        return cusOrderNoticeMapper.selectCusOrderNoticeById(id);
    }

    /**
     * 查询订单通知列表
     * 
     * @param cusOrderNotice 订单通知
     * @return 订单通知
     */
    @Override
    public List<CusOrderNotice> selectCusOrderNoticeList(CusOrderNotice cusOrderNotice)
    {
        return cusOrderNoticeMapper.selectCusOrderNoticeList(cusOrderNotice);
    }

    /**
     * 新增订单通知
     * 
     * @param cusOrderNotice 订单通知
     * @return 结果
     */
    @Override
    public int insertCusOrderNotice(CusOrderNotice cusOrderNotice)
    {
        return cusOrderNoticeMapper.insertCusOrderNotice(cusOrderNotice);
    }

    /**
     * 修改订单通知
     * 
     * @param cusOrderNotice 订单通知
     * @return 结果
     */
    @Override
    public int updateCusOrderNotice(CusOrderNotice cusOrderNotice)
    {
        return cusOrderNoticeMapper.updateCusOrderNotice(cusOrderNotice);
    }

    /**
     * 批量删除订单通知
     * 
     * @param ids 需要删除的订单通知ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderNoticeByIds(Integer[] ids)
    {
        return cusOrderNoticeMapper.deleteCusOrderNoticeByIds(ids);
    }

    /**
     * 删除订单通知信息
     * 
     * @param id 订单通知ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderNoticeById(Integer id)
    {
        return cusOrderNoticeMapper.deleteCusOrderNoticeById(id);
    }

    @Override
    public CusOrderNotice getNewOrderByDeptName() {
        // 获取当前用户登录的用户部门
        LoginUser loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
        String deptName = loginUser.getUser().getDept().getDeptName();

        // 根据部门查询订单通知详细信息
        CusOrderNotice cusOrderNotice = cusOrderNoticeMapper.getNewOrderByDeptName(deptName);

        return cusOrderNotice;
    }
}
