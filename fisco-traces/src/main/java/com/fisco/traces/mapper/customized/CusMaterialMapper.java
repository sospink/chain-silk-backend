package com.fisco.traces.mapper.customized;

import java.util.List;
import com.fisco.traces.domain.customized.CusMaterial;

/**
 * 丝绸材质Mapper接口
 * 
 * @author fisco
 * @date 2025-05-27
 */
public interface CusMaterialMapper 
{
    /**
     * 查询丝绸材质
     * 
     * @param id 丝绸材质ID
     * @return 丝绸材质
     */
    public CusMaterial selectCusMaterialById(Integer id);

    /**
     * 查询丝绸材质列表
     * 
     * @param cusMaterial 丝绸材质
     * @return 丝绸材质集合
     */
    public List<CusMaterial> selectCusMaterialList(CusMaterial cusMaterial);

    /**
     * 新增丝绸材质
     * 
     * @param cusMaterial 丝绸材质
     * @return 结果
     */
    public int insertCusMaterial(CusMaterial cusMaterial);

    /**
     * 修改丝绸材质
     * 
     * @param cusMaterial 丝绸材质
     * @return 结果
     */
    public int updateCusMaterial(CusMaterial cusMaterial);

    /**
     * 删除丝绸材质
     * 
     * @param id 丝绸材质ID
     * @return 结果
     */
    public int deleteCusMaterialById(Integer id);

    /**
     * 批量删除丝绸材质
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteCusMaterialByIds(Integer[] ids);
}
