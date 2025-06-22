package com.fisco.traces.mapper;

import java.util.List;
import com.fisco.traces.domain.CusProduct;

/**
 * 商品信息Mapper接口
 * 
 * @author fisco
 * @date 2025-06-08
 */
public interface CusProductMapper 
{
    /**
     * 查询商品信息
     * 
     * @param id 商品信息ID
     * @return 商品信息
     */
    public CusProduct selectCusProductById(Integer id);

    /**
     * 查询商品信息列表
     * 
     * @param cusProduct 商品信息
     * @return 商品信息集合
     */
    public List<CusProduct> selectCusProductList(CusProduct cusProduct);

    /**
     * 新增商品信息
     * 
     * @param cusProduct 商品信息
     * @return 结果
     */
    public int insertCusProduct(CusProduct cusProduct);

    /**
     * 修改商品信息
     * 
     * @param cusProduct 商品信息
     * @return 结果
     */
    public int updateCusProduct(CusProduct cusProduct);

    /**
     * 删除商品信息
     * 
     * @param id 商品信息ID
     * @return 结果
     */
    public int deleteCusProductById(Long id);

    /**
     * 批量删除商品信息
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteCusProductByIds(Long[] ids);

    public CusProduct selectCusProductByProductNumber(String productNumber);
}
