package com.fisco.traces.service;

import java.util.List;
import com.fisco.traces.domain.CusOrderProcess;

/**
 * 订单工序分配Service接口
 * 
 * @author fisco
 * @date 2025-05-30
 */
public interface ICusOrderProcessService 
{
    /**
     * 查询订单工序分配
     * 
     * @param id 订单工序分配ID
     * @return 订单工序分配
     */
    public CusOrderProcess selectCusOrderProcessById(Long id);

    /**
     * 查询订单工序分配列表
     * 
     * @param cusOrderProcess 订单工序分配
     * @return 订单工序分配集合
     */
    public List<CusOrderProcess> selectCusOrderProcessList(CusOrderProcess cusOrderProcess);

    /**
     * 新增订单工序分配
     * 
     * @param cusOrderProcess 订单工序分配
     * @return 结果
     */
    public int insertCusOrderProcess(CusOrderProcess cusOrderProcess);

    /**
     * 修改订单工序分配
     * 
     * @param cusOrderProcess 订单工序分配
     * @return 结果
     */
    public int updateCusOrderProcess(CusOrderProcess cusOrderProcess);

    /**
     * 批量删除订单工序分配
     * 
     * @param ids 需要删除的订单工序分配ID
     * @return 结果
     */
    public int deleteCusOrderProcessByIds(Long[] ids);

    /**
     * 删除订单工序分配信息
     * 
     * @param id 订单工序分配ID
     * @return 结果
     */
    public int deleteCusOrderProcessById(Long id);

    CusOrderProcess getInfoByOrderId(String orderId);

    List<CusOrderProcess> getListByDeptName();
}
