package com.fisco.traces.service.handle.customized;

import java.util.List;
import com.fisco.traces.domain.customized.CusCraft;

/**
 * 工艺Service接口
 * 
 * @author fisco
 * @date 2025-05-27
 */
public interface ICusCraftService 
{
    /**
     * 查询工艺
     * 
     * @param id 工艺ID
     * @return 工艺
     */
    public CusCraft selectCusCraftById(Integer id);

    /**
     * 查询工艺列表
     * 
     * @param cusCraft 工艺
     * @return 工艺集合
     */
    public List<CusCraft> selectCusCraftList(CusCraft cusCraft);

    /**
     * 新增工艺
     * 
     * @param cusCraft 工艺
     * @return 结果
     */
    public int insertCusCraft(CusCraft cusCraft);

    /**
     * 修改工艺
     * 
     * @param cusCraft 工艺
     * @return 结果
     */
    public int updateCusCraft(CusCraft cusCraft);

    /**
     * 批量删除工艺
     * 
     * @param ids 需要删除的工艺ID
     * @return 结果
     */
    public int deleteCusCraftByIds(Integer[] ids);

    /**
     * 删除工艺信息
     * 
     * @param id 工艺ID
     * @return 结果
     */
    public int deleteCusCraftById(Integer id);
}
