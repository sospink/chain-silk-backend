package com.fisco.traces.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import com.fisco.common.utils.ServletUtils;
import com.fisco.common.utils.uuid.IdUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.CusPt;
import com.fisco.traces.mapper.CusProductMapper;
import com.fisco.traces.mapper.CusPtMapper;
import jdk.nashorn.internal.parser.Token;
import org.checkerframework.checker.units.qual.A;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    private static final Logger log = LoggerFactory.getLogger(CusProductTempleServiceImpl.class);
    @Autowired
    private CusProductTempleMapper cusProductTempleMapper;

    @Autowired
    private CusProductMapper cusProductMapper;

    @Autowired
    private TokenService tokenService;


    @Autowired
    private CusPtMapper cusPtMapper;

    /**
     * 查询商品模版
     * 
     * @param id 商品模版ID
     * @return 商品模版
     */
    @Override
    public CusProductTemple selectCusProductTempleById(String id)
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
        // 设置商品模板的UUID
        String uuid = IdUtils.simpleUUID();
        cusProductTemple.setId(uuid);

        CusPt cusPt = cusPtMapper.selectCusPtByProductNumber(cusProductTemple.getProductId());
        cusPt.setTempleId(uuid);
        cusPtMapper.updateCusPt(cusPt);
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
    public int deleteCusProductTempleByIds(String[] ids)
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
    public int deleteCusProductTempleById(String id)
    {
        return cusProductTempleMapper.deleteCusProductTempleById(id);
    }

    @Override
    public CusProductTemple selectTempleDetailByProductId(String productId) {
        return cusProductTempleMapper.selectTempleDetailByProductId(productId);
    }

    @Override
    public List<CusProductTemple> selectCusProductTempleListByDept() {
        String deptName = tokenService.getLoginUser(ServletUtils
                .getRequest())
                .getUser()
                .getDept()
                .getDeptName();

        CusPt cusPt = new CusPt();
        cusPt.setDept(deptName);
        List<CusPt> cusPts = cusPtMapper.selectCusPtList(cusPt);
        ArrayList<CusProductTemple> productTemples = new ArrayList<>();
        cusPts.forEach(cusPt1 -> {
            productTemples.add(cusProductTempleMapper.selectCusProductTempleById(cusPt1.getTempleId()));;
        });
        return productTemples;
    }
}
