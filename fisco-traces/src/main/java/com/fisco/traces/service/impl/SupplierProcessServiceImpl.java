package com.fisco.traces.service.impl;

import java.util.List;
import com.fisco.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.SupplierProcessMapper;
import com.fisco.traces.domain.SupplierProcess;
import com.fisco.traces.service.handle.customized.ISupplierProcessService;

/**
 * 工序匹配Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-29
 */
@Service
public class SupplierProcessServiceImpl implements ISupplierProcessService 
{
    @Autowired
    private SupplierProcessMapper supplierProcessMapper;

    /**
     * 查询工序匹配
     * 
     * @param id 工序匹配ID
     * @return 工序匹配
     */
    @Override
    public SupplierProcess selectSupplierProcessById(Long id)
    {
        return supplierProcessMapper.selectSupplierProcessById(id);
    }

    /**
     * 查询工序匹配列表
     * 
     * @param supplierProcess 工序匹配
     * @return 工序匹配
     */
    @Override
    public List<SupplierProcess> selectSupplierProcessList(SupplierProcess supplierProcess)
    {
        return supplierProcessMapper.selectSupplierProcessList(supplierProcess);
    }

    /**
     * 新增工序匹配
     * 
     * @param supplierProcess 工序匹配
     * @return 结果
     */
    @Override
    public int insertSupplierProcess(SupplierProcess supplierProcess)
    {
        supplierProcess.setCreateTime(DateUtils.getNowDate());
        return supplierProcessMapper.insertSupplierProcess(supplierProcess);
    }

    /**
     * 修改工序匹配
     * 
     * @param supplierProcess 工序匹配
     * @return 结果
     */
    @Override
    public int updateSupplierProcess(SupplierProcess supplierProcess)
    {
        return supplierProcessMapper.updateSupplierProcess(supplierProcess);
    }

    /**
     * 批量删除工序匹配
     * 
     * @param ids 需要删除的工序匹配ID
     * @return 结果
     */
    @Override
    public int deleteSupplierProcessByIds(Long[] ids)
    {
        return supplierProcessMapper.deleteSupplierProcessByIds(ids);
    }

    /**
     * 删除工序匹配信息
     * 
     * @param id 工序匹配ID
     * @return 结果
     */
    @Override
    public int deleteSupplierProcessById(Long id)
    {
        return supplierProcessMapper.deleteSupplierProcessById(id);
    }
}
