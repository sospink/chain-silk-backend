package com.fisco.traces.service.handle.customized;

import java.util.List;
import com.fisco.traces.domain.customized.CusMaterial;

/**
 * 丝绸材质Service接口
 * 
 * @author fisco
 * @date 2025-05-27
 */
public interface ICusMaterialService 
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
     * 批量删除丝绸材质
     * 
     * @param ids 需要删除的丝绸材质ID
     * @return 结果
     */
    public int deleteCusMaterialByIds(Integer[] ids);

    /**
     * 删除丝绸材质信息
     * 
     * @param id 丝绸材质ID
     * @return 结果
     */
    public int deleteCusMaterialById(Integer id);
}
