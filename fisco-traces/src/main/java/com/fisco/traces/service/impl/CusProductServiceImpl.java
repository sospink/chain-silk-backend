package com.fisco.traces.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.fisco.common.utils.DateUtils;
import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.CusProductTemple;
import com.fisco.traces.domain.CusPt;
import com.fisco.traces.domain.vo.ProductTempleVo;
import com.fisco.traces.mapper.CusProductTempleMapper;
import com.fisco.traces.mapper.CusPtMapper;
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


    @Autowired
    private TokenService tokenService;

    @Autowired
    private CusPtMapper cusPtMapper;


    @Autowired
    private CusProductTempleMapper cusProductTempleMapper;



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

        // 获取当前部门信息
        String deptName = tokenService.getLoginUser(ServletUtils
                .getRequest())
                .getUser()
                .getDept()
                .getDeptName();

        // 商品信息绑定部门信息
        CusPt cusPt = new CusPt();
        cusPt.setDept(deptName);
        cusPt.setProductId(cusProduct.getProductNumber());
        cusPtMapper.insertCusPt(cusPt);

        // 商品添加部门信息
        cusProduct.setDept(deptName);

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

    @Override
    public List<CusProduct> selectCusProductListByDeptName() {
        String deptName = tokenService.getLoginUser(ServletUtils
                        .getRequest())
                .getUser()
                .getDept()
                .getDeptName();

        CusPt cusPt = new CusPt();
        cusPt.setDept(deptName);
        List<CusPt> cusPts = cusPtMapper.selectCusPtList(cusPt);
        List<CusProduct> cusProducts = new ArrayList<>();
        cusPts.forEach(cusPt1 -> {
            cusProducts.add(cusProductMapper.selectCusProductByProductNumber(cusPt1.getProductId()));
        });
        return cusProducts;
    }

    @Override
    public List<ProductTempleVo> selectCusProductListByTemple() {

        // 查询所有的模板关系表
        List<CusPt> cusPts = cusPtMapper.selectCusPtList(new CusPt());

        ArrayList<ProductTempleVo> productTempleVoArrayList = new ArrayList<>();
        // 分别查询商品信息和模板信息
        cusPts.forEach(cusPt -> {
            // 查询商品信息和模板信息
            CusProduct cusProduct = cusProductMapper.selectCusProductByProductNumber(cusPt.getProductId());
            CusProductTemple cusProductTemple = cusProductTempleMapper.selectTempleDetailByProductId(cusPt.getProductId());

            ProductTempleVo productTempleVo = new ProductTempleVo();
            productTempleVo.setId(cusProduct.getId());
            productTempleVo.setName(cusProduct.getName());
            productTempleVo.setTitle(cusProduct.getTitle());
            productTempleVo.setProductNumber(cusProduct.getProductNumber());
            productTempleVo.setPrice(cusProduct.getPrice());
            productTempleVo.setModelUrl(cusProduct.getModelUrl());

            productTempleVo.setSize(cusProductTemple.getSize().split(","));
            productTempleVo.setColor(cusProductTemple.getColor().split(","));
            productTempleVo.setStyles(cusProductTemple.getStyles());

            productTempleVoArrayList.add(productTempleVo);

        });

        return productTempleVoArrayList;
    }
}
