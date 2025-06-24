package com.fisco.traces.service;

import java.util.List;
import com.fisco.traces.domain.CusProcessReport;
import com.fisco.traces.domain.RawMaterialPurchase;

/**
 * 加工过程管理Service接口
 * 
 * @author fisco
 * @date 2025-06-10
 */
public interface ICusProcessReportService 
{
    /**
     * 查询加工过程管理
     * 
     * @param id 加工过程管理ID
     * @return 加工过程管理
     */
    public CusProcessReport selectCusProcessReportById(String id);

    /**
     * 查询加工过程管理列表
     * 
     * @param cusProcessReport 加工过程管理
     * @return 加工过程管理集合
     */
    public List<CusProcessReport> selectCusProcessReportList(CusProcessReport cusProcessReport);

    /**
     * 新增加工过程管理
     * 
     * @param cusProcessReport 加工过程管理
     * @return 结果
     */
    public int insertCusProcessReport(CusProcessReport cusProcessReport);

    /**
     * 修改加工过程管理
     * 
     * @param cusProcessReport 加工过程管理
     * @return 结果
     */
    public int updateCusProcessReport(CusProcessReport cusProcessReport);

    /**
     * 批量删除加工过程管理
     * 
     * @param ids 需要删除的加工过程管理ID
     * @return 结果
     */
    public int deleteCusProcessReportByIds(Integer[] ids);

    /**
     * 删除加工过程管理信息
     * 
     * @param id 加工过程管理ID
     * @return 结果
     */
    public int deleteCusProcessReportById(Integer id);

    List<CusProcessReport> selectCusProcessReportListByUserAndOrderId(String orderId, String operator);

    int insertCusProcessReportByRawMaterialSupply(RawMaterialPurchase rawMaterialPurchase);
}
