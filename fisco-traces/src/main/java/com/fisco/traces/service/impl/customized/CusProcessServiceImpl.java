package com.fisco.traces.service.impl.customized;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.customized.CusProcessMapper;
import com.fisco.traces.domain.customized.CusProcess;
import com.fisco.traces.service.handle.customized.ICusProcessService;

/**
 * 工序信息Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-29
 */
@Service
public class CusProcessServiceImpl implements ICusProcessService 
{
    @Autowired
    private CusProcessMapper cusProcessMapper;

    /**
     * 查询工序信息
     * 
     * @param processId 工序信息ID
     * @return 工序信息
     */
    @Override
    public CusProcess selectCusProcessById(String processId)
    {
        return cusProcessMapper.selectCusProcessById(processId);
    }

    /**
     * 查询工序信息列表
     * 
     * @param cusProcess 工序信息
     * @return 工序信息
     */
    @Override
    public List<CusProcess> selectCusProcessList(CusProcess cusProcess)
    {
        return cusProcessMapper.selectCusProcessList(cusProcess);
    }

    /**
     * 新增工序信息
     * 
     * @param cusProcess 工序信息
     * @return 结果
     */
    @Override
    public int insertCusProcess(CusProcess cusProcess)
    {
        return cusProcessMapper.insertCusProcess(cusProcess);
    }

    /**
     * 修改工序信息
     * 
     * @param cusProcess 工序信息
     * @return 结果
     */
    @Override
    public int updateCusProcess(CusProcess cusProcess)
    {
        return cusProcessMapper.updateCusProcess(cusProcess);
    }

    /**
     * 批量删除工序信息
     * 
     * @param processIds 需要删除的工序信息ID
     * @return 结果
     */
    @Override
    public int deleteCusProcessByIds(String[] processIds)
    {
        return cusProcessMapper.deleteCusProcessByIds(processIds);
    }

    /**
     * 删除工序信息信息
     * 
     * @param processId 工序信息ID
     * @return 结果
     */
    @Override
    public int deleteCusProcessById(String processId)
    {
        return cusProcessMapper.deleteCusProcessById(processId);
    }
}
