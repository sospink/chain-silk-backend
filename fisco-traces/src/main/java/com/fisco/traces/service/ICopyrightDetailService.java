    package com.fisco.traces.service;

import java.util.List;
import com.fisco.traces.domain.CopyrightDetail;

/**
 * 版权详细Service接口
 * 
 * @author fisco
 * @date 2025-06-13
 */
public interface ICopyrightDetailService 
{
    /**
     * 查询版权详细
     * 
     * @param id 版权详细ID
     * @return 版权详细
     */
    public CopyrightDetail selectCopyrightDetailById(Integer id);

    /**
     * 查询版权详细列表
     * 
     * @param copyrightDetail 版权详细
     * @return 版权详细集合
     */
    public List<CopyrightDetail> selectCopyrightDetailList(CopyrightDetail copyrightDetail);

    /**
     * 新增版权详细
     * 
     * @param copyrightDetail 版权详细
     * @return 结果
     */
    public int insertCopyrightDetail(CopyrightDetail copyrightDetail);

    /**
     * 修改版权详细
     * 
     * @param copyrightDetail 版权详细
     * @return 结果
     */
    public int updateCopyrightDetail(CopyrightDetail copyrightDetail);

    /**
     * 批量删除版权详细
     * 
     * @param ids 需要删除的版权详细ID
     * @return 结果
     */
    public int deleteCopyrightDetailByIds(Integer[] ids);

    /**
     * 删除版权详细信息
     * 
     * @param id 版权详细ID
     * @return 结果
     */
    public int deleteCopyrightDetailById(Integer id);
}
