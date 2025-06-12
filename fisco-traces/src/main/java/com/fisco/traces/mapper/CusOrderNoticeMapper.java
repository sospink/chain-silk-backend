package com.fisco.traces.mapper;

import java.util.List;
import com.fisco.traces.domain.CusOrderNotice;

/**
 * 订单通知Mapper接口
 * 
 * @author fisco
 * @date 2025-06-11
 */
public interface CusOrderNoticeMapper 
{
    /**
     * 查询订单通知
     * 
     * @param id 订单通知ID
     * @return 订单通知
     */
    public CusOrderNotice selectCusOrderNoticeById(Integer id);

    /**
     * 查询订单通知列表
     * 
     * @param cusOrderNotice 订单通知
     * @return 订单通知集合
     */
    public List<CusOrderNotice> selectCusOrderNoticeList(CusOrderNotice cusOrderNotice);

    /**
     * 新增订单通知
     * 
     * @param cusOrderNotice 订单通知
     * @return 结果
     */
    public int insertCusOrderNotice(CusOrderNotice cusOrderNotice);

    /**
     * 修改订单通知
     * 
     * @param cusOrderNotice 订单通知
     * @return 结果
     */
    public int updateCusOrderNotice(CusOrderNotice cusOrderNotice);

    /**
     * 删除订单通知
     * 
     * @param id 订单通知ID
     * @return 结果
     */
    public int deleteCusOrderNoticeById(Integer id);

    /**
     * 批量删除订单通知
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteCusOrderNoticeByIds(Integer[] ids);


    public CusOrderNotice getNewOrderByDeptName(String deptName);
}
