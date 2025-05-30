package com.fisco.traces.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.SupplierProcessMappingMapper;
import com.fisco.traces.domain.SupplierProcessMapping;
import com.fisco.traces.service.handle.customized.ISupplierProcessMappingService;

/**
 * spmappingService业务层处理
 * 
 * @author fisco
 * @date 2025-05-26
 */
@Service
public class SupplierProcessMappingServiceImpl implements ISupplierProcessMappingService 
{
    @Autowired
    private SupplierProcessMappingMapper supplierProcessMappingMapper;

    /**
     * 查询spmapping
     * 
     * @param mappingId spmappingID
     * @return spmapping
     */
    @Override
    public SupplierProcessMapping selectSupplierProcessMappingById(String mappingId)
    {
        return supplierProcessMappingMapper.selectSupplierProcessMappingById(mappingId);
    }

    /**
     * 查询spmapping列表
     * 
     * @param supplierProcessMapping spmapping
     * @return spmapping
     */
    @Override
    public List<SupplierProcessMapping> selectSupplierProcessMappingList(SupplierProcessMapping supplierProcessMapping)
    {
        return supplierProcessMappingMapper.selectSupplierProcessMappingList(supplierProcessMapping);
    }

    /**
     * 新增spmapping
     * 
     * @param supplierProcessMapping spmapping
     * @return 结果
     */
    @Override
    public int insertSupplierProcessMapping(SupplierProcessMapping supplierProcessMapping)
    {
        return supplierProcessMappingMapper.insertSupplierProcessMapping(supplierProcessMapping);
    }

    /**
     * 修改spmapping
     * 
     * @param supplierProcessMapping spmapping
     * @return 结果
     */
    @Override
    public int updateSupplierProcessMapping(SupplierProcessMapping supplierProcessMapping)
    {
        return supplierProcessMappingMapper.updateSupplierProcessMapping(supplierProcessMapping);
    }

    /**
     * 批量删除spmapping
     * 
     * @param mappingIds 需要删除的spmappingID
     * @return 结果
     */
    @Override
    public int deleteSupplierProcessMappingByIds(String[] mappingIds)
    {
        return supplierProcessMappingMapper.deleteSupplierProcessMappingByIds(mappingIds);
    }

    /**
     * 删除spmapping信息
     * 
     * @param mappingId spmappingID
     * @return 结果
     */
    @Override
    public int deleteSupplierProcessMappingById(String mappingId)
    {
        return supplierProcessMappingMapper.deleteSupplierProcessMappingById(mappingId);
    }
}
