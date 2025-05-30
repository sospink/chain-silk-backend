package com.fisco.traces.service.impl.customized;

import java.util.List;
import com.fisco.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.customized.CusWeavingMapper;
import com.fisco.traces.domain.customized.CusWeaving;
import com.fisco.traces.service.handle.customized.ICusWeavingService;

/**
 * 织造工艺Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-27
 */
@Service
public class CusWeavingServiceImpl implements ICusWeavingService 
{
    @Autowired
    private CusWeavingMapper cusWeavingMapper;

    /**
     * 查询织造工艺
     * 
     * @param id 织造工艺ID
     * @return 织造工艺
     */
    @Override
    public CusWeaving selectCusWeavingById(Integer id)
    {
        return cusWeavingMapper.selectCusWeavingById(id);
    }

    /**
     * 查询织造工艺列表
     * 
     * @param cusWeaving 织造工艺
     * @return 织造工艺
     */
    @Override
    public List<CusWeaving> selectCusWeavingList(CusWeaving cusWeaving)
    {
        return cusWeavingMapper.selectCusWeavingList(cusWeaving);
    }

    /**
     * 新增织造工艺
     * 
     * @param cusWeaving 织造工艺
     * @return 结果
     */
    @Override
    public int insertCusWeaving(CusWeaving cusWeaving)
    {
        cusWeaving.setCreateTime(DateUtils.getNowDate());
        return cusWeavingMapper.insertCusWeaving(cusWeaving);
    }

    /**
     * 修改织造工艺
     * 
     * @param cusWeaving 织造工艺
     * @return 结果
     */
    @Override
    public int updateCusWeaving(CusWeaving cusWeaving)
    {
        cusWeaving.setUpdateTime(DateUtils.getNowDate());
        return cusWeavingMapper.updateCusWeaving(cusWeaving);
    }

    /**
     * 批量删除织造工艺
     * 
     * @param ids 需要删除的织造工艺ID
     * @return 结果
     */
    @Override
    public int deleteCusWeavingByIds(Integer[] ids)
    {
        return cusWeavingMapper.deleteCusWeavingByIds(ids);
    }

    /**
     * 删除织造工艺信息
     * 
     * @param id 织造工艺ID
     * @return 结果
     */
    @Override
    public int deleteCusWeavingById(Integer id)
    {
        return cusWeavingMapper.deleteCusWeavingById(id);
    }
}
