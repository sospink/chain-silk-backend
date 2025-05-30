package com.fisco.traces.service.impl.customized;

import java.util.List;
import com.fisco.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.customized.CusPatternMapper;
import com.fisco.traces.domain.customized.CusPattern;
import com.fisco.traces.service.handle.customized.ICusPatternService;

/**
 * 图案模板Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-27
 */
@Service
public class CusPatternServiceImpl implements ICusPatternService 
{
    @Autowired
    private CusPatternMapper cusPatternMapper;

    /**
     * 查询图案模板
     * 
     * @param id 图案模板ID
     * @return 图案模板
     */
    @Override
    public CusPattern selectCusPatternById(Integer id)
    {
        return cusPatternMapper.selectCusPatternById(id);
    }

    /**
     * 查询图案模板列表
     * 
     * @param cusPattern 图案模板
     * @return 图案模板
     */
    @Override
    public List<CusPattern> selectCusPatternList(CusPattern cusPattern)
    {
        return cusPatternMapper.selectCusPatternList(cusPattern);
    }

    /**
     * 新增图案模板
     * 
     * @param cusPattern 图案模板
     * @return 结果
     */
    @Override
    public int insertCusPattern(CusPattern cusPattern)
    {
        cusPattern.setCreateTime(DateUtils.getNowDate());
        return cusPatternMapper.insertCusPattern(cusPattern);
    }

    /**
     * 修改图案模板
     * 
     * @param cusPattern 图案模板
     * @return 结果
     */
    @Override
    public int updateCusPattern(CusPattern cusPattern)
    {
        cusPattern.setUpdateTime(DateUtils.getNowDate());
        return cusPatternMapper.updateCusPattern(cusPattern);
    }

    /**
     * 批量删除图案模板
     * 
     * @param ids 需要删除的图案模板ID
     * @return 结果
     */
    @Override
    public int deleteCusPatternByIds(Integer[] ids)
    {
        return cusPatternMapper.deleteCusPatternByIds(ids);
    }

    /**
     * 删除图案模板信息
     * 
     * @param id 图案模板ID
     * @return 结果
     */
    @Override
    public int deleteCusPatternById(Integer id)
    {
        return cusPatternMapper.deleteCusPatternById(id);
    }
}
