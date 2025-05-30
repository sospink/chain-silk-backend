package com.fisco.traces.service.impl.customized;

import java.util.List;
import com.fisco.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.customized.CusCraftMapper;
import com.fisco.traces.domain.customized.CusCraft;
import com.fisco.traces.service.handle.customized.ICusCraftService;

/**
 * 工艺Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-27
 */
@Service
public class CusCraftServiceImpl implements ICusCraftService 
{
    @Autowired
    private CusCraftMapper cusCraftMapper;

    /**
     * 查询工艺
     * 
     * @param id 工艺ID
     * @return 工艺
     */
    @Override
    public CusCraft selectCusCraftById(Integer id)
    {
        return cusCraftMapper.selectCusCraftById(id);
    }

    /**
     * 查询工艺列表
     * 
     * @param cusCraft 工艺
     * @return 工艺
     */
    @Override
    public List<CusCraft> selectCusCraftList(CusCraft cusCraft)
    {
        return cusCraftMapper.selectCusCraftList(cusCraft);
    }

    /**
     * 新增工艺
     * 
     * @param cusCraft 工艺
     * @return 结果
     */
    @Override
    public int insertCusCraft(CusCraft cusCraft)
    {
        cusCraft.setCreateTime(DateUtils.getNowDate());
        return cusCraftMapper.insertCusCraft(cusCraft);
    }

    /**
     * 修改工艺
     * 
     * @param cusCraft 工艺
     * @return 结果
     */
    @Override
    public int updateCusCraft(CusCraft cusCraft)
    {
        cusCraft.setUpdateTime(DateUtils.getNowDate());
        return cusCraftMapper.updateCusCraft(cusCraft);
    }

    /**
     * 批量删除工艺
     * 
     * @param ids 需要删除的工艺ID
     * @return 结果
     */
    @Override
    public int deleteCusCraftByIds(Integer[] ids)
    {
        return cusCraftMapper.deleteCusCraftByIds(ids);
    }

    /**
     * 删除工艺信息
     * 
     * @param id 工艺ID
     * @return 结果
     */
    @Override
    public int deleteCusCraftById(Integer id)
    {
        return cusCraftMapper.deleteCusCraftById(id);
    }
}
