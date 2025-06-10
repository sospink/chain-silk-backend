package com.fisco.traces.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.CusProcessReportMapper;
import com.fisco.traces.domain.CusProcessReport;
import com.fisco.traces.service.ICusProcessReportService;

/**
 * 加工过程管理Service业务层处理
 * 
 * @author fisco
 * @date 2025-06-10
 */
@Service
public class CusProcessReportServiceImpl implements ICusProcessReportService 
{
    @Autowired
    private CusProcessReportMapper cusProcessReportMapper;

    /**
     * 查询加工过程管理
     * 
     * @param id 加工过程管理ID
     * @return 加工过程管理
     */
    @Override
    public CusProcessReport selectCusProcessReportById(Integer id)
    {
        return cusProcessReportMapper.selectCusProcessReportById(id);
    }

    /**
     * 查询加工过程管理列表
     * 
     * @param cusProcessReport 加工过程管理
     * @return 加工过程管理
     */
    @Override
    public List<CusProcessReport> selectCusProcessReportList(CusProcessReport cusProcessReport)
    {
        return cusProcessReportMapper.selectCusProcessReportList(cusProcessReport);
    }

    /**
     * 新增加工过程管理
     * 
     * @param cusProcessReport 加工过程管理
     * @return 结果
     */
    @Override
    public int insertCusProcessReport(CusProcessReport cusProcessReport)
    {
        return cusProcessReportMapper.insertCusProcessReport(cusProcessReport);
    }

    /**
     * 修改加工过程管理
     * 
     * @param cusProcessReport 加工过程管理
     * @return 结果
     */
    @Override
    public int updateCusProcessReport(CusProcessReport cusProcessReport)
    {
        return cusProcessReportMapper.updateCusProcessReport(cusProcessReport);
    }

    /**
     * 批量删除加工过程管理
     * 
     * @param ids 需要删除的加工过程管理ID
     * @return 结果
     */
    @Override
    public int deleteCusProcessReportByIds(Integer[] ids)
    {
        return cusProcessReportMapper.deleteCusProcessReportByIds(ids);
    }

    /**
     * 删除加工过程管理信息
     * 
     * @param id 加工过程管理ID
     * @return 结果
     */
    @Override
    public int deleteCusProcessReportById(Integer id)
    {
        return cusProcessReportMapper.deleteCusProcessReportById(id);
    }
}
