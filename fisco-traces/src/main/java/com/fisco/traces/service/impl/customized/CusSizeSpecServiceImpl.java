package com.fisco.traces.service.impl.customized;

import java.util.List;
import com.fisco.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.customized.CusSizeSpecMapper;
import com.fisco.traces.domain.customized.CusSizeSpec;
import com.fisco.traces.service.handle.customized.ICusSizeSpecService;

/**
 * 尺寸管理Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-27
 */
@Service
public class CusSizeSpecServiceImpl implements ICusSizeSpecService 
{
    @Autowired
    private CusSizeSpecMapper cusSizeSpecMapper;

    /**
     * 查询尺寸管理
     * 
     * @param id 尺寸管理ID
     * @return 尺寸管理
     */
    @Override
    public CusSizeSpec selectCusSizeSpecById(Integer id)
    {
        return cusSizeSpecMapper.selectCusSizeSpecById(id);
    }

    /**
     * 查询尺寸管理列表
     * 
     * @param cusSizeSpec 尺寸管理
     * @return 尺寸管理
     */
    @Override
    public List<CusSizeSpec> selectCusSizeSpecList(CusSizeSpec cusSizeSpec)
    {
        return cusSizeSpecMapper.selectCusSizeSpecList(cusSizeSpec);
    }

    /**
     * 新增尺寸管理
     * 
     * @param cusSizeSpec 尺寸管理
     * @return 结果
     */
    @Override
    public int insertCusSizeSpec(CusSizeSpec cusSizeSpec)
    {
        cusSizeSpec.setCreateTime(DateUtils.getNowDate());
        return cusSizeSpecMapper.insertCusSizeSpec(cusSizeSpec);
    }

    /**
     * 修改尺寸管理
     * 
     * @param cusSizeSpec 尺寸管理
     * @return 结果
     */
    @Override
    public int updateCusSizeSpec(CusSizeSpec cusSizeSpec)
    {
        cusSizeSpec.setUpdateTime(DateUtils.getNowDate());
        return cusSizeSpecMapper.updateCusSizeSpec(cusSizeSpec);
    }

    /**
     * 批量删除尺寸管理
     * 
     * @param ids 需要删除的尺寸管理ID
     * @return 结果
     */
    @Override
    public int deleteCusSizeSpecByIds(Integer[] ids)
    {
        return cusSizeSpecMapper.deleteCusSizeSpecByIds(ids);
    }

    /**
     * 删除尺寸管理信息
     * 
     * @param id 尺寸管理ID
     * @return 结果
     */
    @Override
    public int deleteCusSizeSpecById(Integer id)
    {
        return cusSizeSpecMapper.deleteCusSizeSpecById(id);
    }
}
