package com.fisco.traces.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.CopyrightDetailMapper;
import com.fisco.traces.domain.CopyrightDetail;
import com.fisco.traces.service.ICopyrightDetailService;

/**
 * 版权详细Service业务层处理
 * 
 * @author fisco
 * @date 2025-06-13
 */
@Service
public class CopyrightDetailServiceImpl implements ICopyrightDetailService 
{
    @Autowired
    private CopyrightDetailMapper copyrightDetailMapper;

    /**
     * 查询版权详细
     * 
     * @param id 版权详细ID
     * @return 版权详细
     */
    @Override
    public CopyrightDetail selectCopyrightDetailById(Integer id)
    {
        return copyrightDetailMapper.selectCopyrightDetailById(id);
    }

    /**
     * 查询版权详细列表
     * 
     * @param copyrightDetail 版权详细
     * @return 版权详细
     */
    @Override
    public List<CopyrightDetail> selectCopyrightDetailList(CopyrightDetail copyrightDetail)
    {
        return copyrightDetailMapper.selectCopyrightDetailList(copyrightDetail);
    }

    /**
     * 新增版权详细
     * 
     * @param copyrightDetail 版权详细
     * @return 结果
     */
    @Override
    public int insertCopyrightDetail(CopyrightDetail copyrightDetail)
    {
        return copyrightDetailMapper.insertCopyrightDetail(copyrightDetail);
    }

    /**
     * 修改版权详细
     * 
     * @param copyrightDetail 版权详细
     * @return 结果
     */
    @Override
    public int updateCopyrightDetail(CopyrightDetail copyrightDetail)
    {
        return copyrightDetailMapper.updateCopyrightDetail(copyrightDetail);
    }

    /**
     * 批量删除版权详细
     * 
     * @param ids 需要删除的版权详细ID
     * @return 结果
     */
    @Override
    public int deleteCopyrightDetailByIds(Integer[] ids)
    {
        return copyrightDetailMapper.deleteCopyrightDetailByIds(ids);
    }

    /**
     * 删除版权详细信息
     * 
     * @param id 版权详细ID
     * @return 结果
     */
    @Override
    public int deleteCopyrightDetailById(Integer id)
    {
        return copyrightDetailMapper.deleteCopyrightDetailById(id);
    }
}
