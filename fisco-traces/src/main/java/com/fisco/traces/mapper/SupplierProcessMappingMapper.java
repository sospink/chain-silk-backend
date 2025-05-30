package com.fisco.traces.mapper;

import java.util.List;
import com.fisco.traces.domain.SupplierProcessMapping;

/**
 * spmappingMapper接口
 * 
 * @author fisco
 * @date 2025-05-26
 */
public interface SupplierProcessMappingMapper 
{
    /**
     * 查询spmapping
     * 
     * @param mappingId spmappingID
     * @return spmapping
     */
    public SupplierProcessMapping selectSupplierProcessMappingById(String mappingId);

    /**
     * 查询spmapping列表
     * 
     * @param supplierProcessMapping spmapping
     * @return spmapping集合
     */
    public List<SupplierProcessMapping> selectSupplierProcessMappingList(SupplierProcessMapping supplierProcessMapping);

    /**
     * 新增spmapping
     * 
     * @param supplierProcessMapping spmapping
     * @return 结果
     */
    public int insertSupplierProcessMapping(SupplierProcessMapping supplierProcessMapping);

    /**
     * 修改spmapping
     * 
     * @param supplierProcessMapping spmapping
     * @return 结果
     */
    public int updateSupplierProcessMapping(SupplierProcessMapping supplierProcessMapping);

    /**
     * 删除spmapping
     * 
     * @param mappingId spmappingID
     * @return 结果
     */
    public int deleteSupplierProcessMappingById(String mappingId);

    /**
     * 批量删除spmapping
     * 
     * @param mappingIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteSupplierProcessMappingByIds(String[] mappingIds);
}
