package com.fisco.traces.service;

import java.util.List;
import com.fisco.traces.domain.CusProductTemple;

/**
 * 商品模版Service接口
 * 
 * @author fisco
 * @date 2025-06-13
 */
public interface ICusProductTempleService 
{
    /**
     * 查询商品模版
     * 
     * @param id 商品模版ID
     * @return 商品模版
     */
    public CusProductTemple selectCusProductTempleById(String id);

    /**
     * 查询商品模版列表
     * 
     * @param cusProductTemple 商品模版
     * @return 商品模版集合
     */
    public List<CusProductTemple> selectCusProductTempleList(CusProductTemple cusProductTemple);

    /**
     * 新增商品模版
     * 
     * @param cusProductTemple 商品模版
     * @return 结果
     */
    public int insertCusProductTemple(CusProductTemple cusProductTemple);

    /**
     * 修改商品模版
     * 
     * @param cusProductTemple 商品模版
     * @return 结果
     */
    public int updateCusProductTemple(CusProductTemple cusProductTemple);

    /**
     * 批量删除商品模版
     * 
     * @param ids 需要删除的商品模版ID
     * @return 结果
     */
    public int deleteCusProductTempleByIds(String[] ids);

    /**
     * 删除商品模版信息
     * 
     * @param id 商品模版ID
     * @return 结果
     */
    public int deleteCusProductTempleById(String id);

    public CusProductTemple selectTempleDetailByProductId(String productId);


    List<CusProductTemple> selectCusProductTempleListByDept();

}
