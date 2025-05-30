package com.fisco.traces.service.impl.customized;

import java.util.List;
import com.fisco.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.customized.CusMaterialMapper;
import com.fisco.traces.domain.customized.CusMaterial;
import com.fisco.traces.service.handle.customized.ICusMaterialService;

/**
 * 丝绸材质Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-27
 */
@Service
public class CusMaterialServiceImpl implements ICusMaterialService 
{
    @Autowired
    private CusMaterialMapper cusMaterialMapper;

    /**
     * 查询丝绸材质
     * 
     * @param id 丝绸材质ID
     * @return 丝绸材质
     */
    @Override
    public CusMaterial selectCusMaterialById(Integer id)
    {
        return cusMaterialMapper.selectCusMaterialById(id);
    }

    /**
     * 查询丝绸材质列表
     * 
     * @param cusMaterial 丝绸材质
     * @return 丝绸材质
     */
    @Override
    public List<CusMaterial> selectCusMaterialList(CusMaterial cusMaterial)
    {
        return cusMaterialMapper.selectCusMaterialList(cusMaterial);
    }

    /**
     * 新增丝绸材质
     * 
     * @param cusMaterial 丝绸材质
     * @return 结果
     */
    @Override
    public int insertCusMaterial(CusMaterial cusMaterial)
    {
        cusMaterial.setCreateTime(DateUtils.getNowDate());
        return cusMaterialMapper.insertCusMaterial(cusMaterial);
    }

    /**
     * 修改丝绸材质
     * 
     * @param cusMaterial 丝绸材质
     * @return 结果
     */
    @Override
    public int updateCusMaterial(CusMaterial cusMaterial)
    {
        cusMaterial.setUpdateTime(DateUtils.getNowDate());
        return cusMaterialMapper.updateCusMaterial(cusMaterial);
    }

    /**
     * 批量删除丝绸材质
     * 
     * @param ids 需要删除的丝绸材质ID
     * @return 结果
     */
    @Override
    public int deleteCusMaterialByIds(Integer[] ids)
    {
        return cusMaterialMapper.deleteCusMaterialByIds(ids);
    }

    /**
     * 删除丝绸材质信息
     * 
     * @param id 丝绸材质ID
     * @return 结果
     */
    @Override
    public int deleteCusMaterialById(Integer id)
    {
        return cusMaterialMapper.deleteCusMaterialById(id);
    }
}
