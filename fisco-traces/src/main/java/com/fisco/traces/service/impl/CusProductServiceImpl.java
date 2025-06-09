package com.fisco.traces.service.impl;

import java.util.List;
import com.fisco.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.CusProductMapper;
import com.fisco.traces.domain.CusProduct;
import com.fisco.traces.service.ICusProductService;

/**
 * 商品信息Service业务层处理
 * 
 * @author fisco
 * @date 2025-06-08
 */
@Service
public class CusProductServiceImpl implements ICusProductService 
{
    @Autowired
    private CusProductMapper cusProductMapper;

    /**
     * 查询商品信息
     * 
     * @param id 商品信息ID
     * @return 商品信息
     */
    @Override
    public CusProduct selectCusProductById(Integer id)
    {
        return cusProductMapper.selectCusProductById(id);
    }

    /**
     * 查询商品信息列表
     * 
     * @param cusProduct 商品信息
     * @return 商品信息
     */
    @Override
    public List<CusProduct> selectCusProductList(CusProduct cusProduct)
    {
        return cusProductMapper.selectCusProductList(cusProduct);
    }

    /**
     * 新增商品信息
     * 
     * @param cusProduct 商品信息
     * @return 结果
     */
    @Override
    public int insertCusProduct(CusProduct cusProduct)
    {
        cusProduct.setCreateTime(DateUtils.getNowDate());
        return cusProductMapper.insertCusProduct(cusProduct);
    }

    /**
     * 修改商品信息
     * 
     * @param cusProduct 商品信息
     * @return 结果
     */
    @Override
    public int updateCusProduct(CusProduct cusProduct)
    {
        cusProduct.setUpdateTime(DateUtils.getNowDate());
        return cusProductMapper.updateCusProduct(cusProduct);
    }

    /**
     * 批量删除商品信息
     * 
     * @param ids 需要删除的商品信息ID
     * @return 结果
     */
    @Override
    public int deleteCusProductByIds(Long[] ids)
    {
        return cusProductMapper.deleteCusProductByIds(ids);
    }

    /**
     * 删除商品信息信息
     * 
     * @param id 商品信息ID
     * @return 结果
     */
    @Override
    public int deleteCusProductById(Long id)
    {
        return cusProductMapper.deleteCusProductById(id);
    }
}
