package com.fisco.traces.service.handle.customized;

import java.util.List;
import com.fisco.traces.domain.customized.CusWeaving;

/**
 * 织造工艺Service接口
 * 
 * @author fisco
 * @date 2025-05-27
 */
public interface ICusWeavingService 
{
    /**
     * 查询织造工艺
     * 
     * @param id 织造工艺ID
     * @return 织造工艺
     */
    public CusWeaving selectCusWeavingById(Integer id);

    /**
     * 查询织造工艺列表
     * 
     * @param cusWeaving 织造工艺
     * @return 织造工艺集合
     */
    public List<CusWeaving> selectCusWeavingList(CusWeaving cusWeaving);

    /**
     * 新增织造工艺
     * 
     * @param cusWeaving 织造工艺
     * @return 结果
     */
    public int insertCusWeaving(CusWeaving cusWeaving);

    /**
     * 修改织造工艺
     * 
     * @param cusWeaving 织造工艺
     * @return 结果
     */
    public int updateCusWeaving(CusWeaving cusWeaving);

    /**
     * 批量删除织造工艺
     * 
     * @param ids 需要删除的织造工艺ID
     * @return 结果
     */
    public int deleteCusWeavingByIds(Integer[] ids);

    /**
     * 删除织造工艺信息
     * 
     * @param id 织造工艺ID
     * @return 结果
     */
    public int deleteCusWeavingById(Integer id);
}
