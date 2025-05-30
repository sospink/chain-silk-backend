package com.fisco.traces.service.handle.customized;

import java.util.List;
import com.fisco.traces.domain.customized.CusSizeSpec;

/**
 * 尺寸管理Service接口
 * 
 * @author fisco
 * @date 2025-05-27
 */
public interface ICusSizeSpecService 
{
    /**
     * 查询尺寸管理
     * 
     * @param id 尺寸管理ID
     * @return 尺寸管理
     */
    public CusSizeSpec selectCusSizeSpecById(Integer id);

    /**
     * 查询尺寸管理列表
     * 
     * @param cusSizeSpec 尺寸管理
     * @return 尺寸管理集合
     */
    public List<CusSizeSpec> selectCusSizeSpecList(CusSizeSpec cusSizeSpec);

    /**
     * 新增尺寸管理
     * 
     * @param cusSizeSpec 尺寸管理
     * @return 结果
     */
    public int insertCusSizeSpec(CusSizeSpec cusSizeSpec);

    /**
     * 修改尺寸管理
     * 
     * @param cusSizeSpec 尺寸管理
     * @return 结果
     */
    public int updateCusSizeSpec(CusSizeSpec cusSizeSpec);

    /**
     * 批量删除尺寸管理
     * 
     * @param ids 需要删除的尺寸管理ID
     * @return 结果
     */
    public int deleteCusSizeSpecByIds(Integer[] ids);

    /**
     * 删除尺寸管理信息
     * 
     * @param id 尺寸管理ID
     * @return 结果
     */
    public int deleteCusSizeSpecById(Integer id);
}
