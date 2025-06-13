package com.fisco.traces.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.CusProductTempleMapper;
import com.fisco.traces.domain.CusProductTemple;
import com.fisco.traces.service.ICusProductTempleService;

/**
 * 商品模版Service业务层处理
 * 
 * @author fisco
 * @date 2025-06-13
 */
@Service
public class CusProductTempleServiceImpl implements ICusProductTempleService 
{
    @Autowired
    private CusProductTempleMapper cusProductTempleMapper;

    /**
     * 查询商品模版
     * 
     * @param id 商品模版ID
     * @return 商品模版
     */
    @Override
    public CusProductTemple selectCusProductTempleById(Integer id)
    {
        return cusProductTempleMapper.selectCusProductTempleById(id);
    }

    /**
     * 查询商品模版列表
     * 
     * @param cusProductTemple 商品模版
     * @return 商品模版
     */
    @Override
    public List<CusProductTemple> selectCusProductTempleList(CusProductTemple cusProductTemple)
    {
        return cusProductTempleMapper.selectCusProductTempleList(cusProductTemple);
    }

    /**
     * 新增商品模版
     * 
     * @param cusProductTemple 商品模版
     * @return 结果
     */
    @Override
    public int insertCusProductTemple(CusProductTemple cusProductTemple)
    {
        return cusProductTempleMapper.insertCusProductTemple(cusProductTemple);
    }

    /**
     * 修改商品模版
     * 
     * @param cusProductTemple 商品模版
     * @return 结果
     */
    @Override
    public int updateCusProductTemple(CusProductTemple cusProductTemple)
    {
        return cusProductTempleMapper.updateCusProductTemple(cusProductTemple);
    }

    /**
     * 批量删除商品模版
     * 
     * @param ids 需要删除的商品模版ID
     * @return 结果
     */
    @Override
    public int deleteCusProductTempleByIds(Integer[] ids)
    {
        return cusProductTempleMapper.deleteCusProductTempleByIds(ids);
    }

    /**
     * 删除商品模版信息
     * 
     * @param id 商品模版ID
     * @return 结果
     */
    @Override
    public int deleteCusProductTempleById(Integer id)
    {
        return cusProductTempleMapper.deleteCusProductTempleById(id);
    }

    @Override
    public CusProductTemple selectTempleDetailByProductId(String productId) {
        return cusProductTempleMapper.selectTempleDetailByProductId(productId);
    }
}
