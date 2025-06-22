package com.fisco.traces.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.CusPtMapper;
import com.fisco.traces.domain.CusPt;
import com.fisco.traces.service.ICusPtService;

/**
 * 商品模板关系Service业务层处理
 * 
 * @author fisco
 * @date 2025-06-22
 */
@Service
public class CusPtServiceImpl implements ICusPtService 
{
    @Autowired
    private CusPtMapper cusPtMapper;

    /**
     * 查询商品模板关系
     * 
     * @param id 商品模板关系ID
     * @return 商品模板关系
     */
    @Override
    public CusPt selectCusPtById(Integer id)
    {
        return cusPtMapper.selectCusPtById(id);
    }

    /**
     * 查询商品模板关系列表
     * 
     * @param cusPt 商品模板关系
     * @return 商品模板关系
     */
    @Override
    public List<CusPt> selectCusPtList(CusPt cusPt)
    {
        return cusPtMapper.selectCusPtList(cusPt);
    }

    /**
     * 新增商品模板关系
     * 
     * @param cusPt 商品模板关系
     * @return 结果
     */
    @Override
    public int insertCusPt(CusPt cusPt)
    {
        return cusPtMapper.insertCusPt(cusPt);
    }

    /**
     * 修改商品模板关系
     * 
     * @param cusPt 商品模板关系
     * @return 结果
     */
    @Override
    public int updateCusPt(CusPt cusPt)
    {
        return cusPtMapper.updateCusPt(cusPt);
    }

    /**
     * 批量删除商品模板关系
     * 
     * @param ids 需要删除的商品模板关系ID
     * @return 结果
     */
    @Override
    public int deleteCusPtByIds(Integer[] ids)
    {
        return cusPtMapper.deleteCusPtByIds(ids);
    }

    /**
     * 删除商品模板关系信息
     * 
     * @param id 商品模板关系ID
     * @return 结果
     */
    @Override
    public int deleteCusPtById(Integer id)
    {
        return cusPtMapper.deleteCusPtById(id);
    }
}
