package com.fisco.traces.mapper.customized;

import java.util.List;
import com.fisco.traces.domain.customized.CusPattern;
import org.apache.ibatis.annotations.Param;

/**
 * 图案模板Mapper接口
 * 
 * @author fisco
 * @date 2025-05-27
 */
public interface CusPatternMapper 
{
    /**
     * 查询图案模板
     * 
     * @param id 图案模板ID
     * @return 图案模板
     */
    public CusPattern selectCusPatternById(Integer id);

    /**
     * 查询图案模板列表
     * 
     * @param cusPattern 图案模板
     * @return 图案模板集合
     */
    public List<CusPattern> selectCusPatternList(CusPattern cusPattern);

    /**
     * 新增图案模板
     * 
     * @param cusPattern 图案模板
     * @return 结果
     */
    public int insertCusPattern(CusPattern cusPattern);

    /**
     * 修改图案模板
     * 
     * @param cusPattern 图案模板
     * @return 结果
     */
    public int updateCusPattern(CusPattern cusPattern);

    /**
     * 删除图案模板
     * 
     * @param id 图案模板ID
     * @return 结果
     */
    public int deleteCusPatternById(Integer id);

    /**
     * 批量删除图案模板
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteCusPatternByIds(Integer[] ids);

    CusPattern selectCusPatternByName(@Param(value = "name") String name);
}
