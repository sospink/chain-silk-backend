package com.fisco.traces.mapper;

import java.util.List;
import com.fisco.traces.domain.CusPt;

/**
 * 商品模板关系Mapper接口
 * 
 * @author fisco
 * @date 2025-06-22
 */
public interface CusPtMapper 
{
    /**
     * 查询商品模板关系
     * 
     * @param id 商品模板关系ID
     * @return 商品模板关系
     */
    public CusPt selectCusPtById(Integer id);

    /**
     * 查询商品模板关系列表
     * 
     * @param cusPt 商品模板关系
     * @return 商品模板关系集合
     */
    public List<CusPt> selectCusPtList(CusPt cusPt);

    /**
     * 新增商品模板关系
     * 
     * @param cusPt 商品模板关系
     * @return 结果
     */
    public int insertCusPt(CusPt cusPt);

    /**
     * 修改商品模板关系
     * 
     * @param cusPt 商品模板关系
     * @return 结果
     */
    public int updateCusPt(CusPt cusPt);

    /**
     * 删除商品模板关系
     * 
     * @param id 商品模板关系ID
     * @return 结果
     */
    public int deleteCusPtById(Integer id);

    /**
     * 批量删除商品模板关系
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteCusPtByIds(Integer[] ids);


    public CusPt selectCusPtByProductNumber(String productId);
}
