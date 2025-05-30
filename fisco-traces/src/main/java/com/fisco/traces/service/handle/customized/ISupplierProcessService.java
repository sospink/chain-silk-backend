package com.fisco.traces.service.handle.customized;

import java.util.List;
import com.fisco.traces.domain.SupplierProcess;

/**
 * 工序匹配Service接口
 * 
 * @author fisco
 * @date 2025-05-29
 */
public interface ISupplierProcessService 
{
    /**
     * 查询工序匹配
     * 
     * @param id 工序匹配ID
     * @return 工序匹配
     */
    public SupplierProcess selectSupplierProcessById(Long id);

    /**
     * 查询工序匹配列表
     * 
     * @param supplierProcess 工序匹配
     * @return 工序匹配集合
     */
    public List<SupplierProcess> selectSupplierProcessList(SupplierProcess supplierProcess);

    /**
     * 新增工序匹配
     * 
     * @param supplierProcess 工序匹配
     * @return 结果
     */
    public int insertSupplierProcess(SupplierProcess supplierProcess);

    /**
     * 修改工序匹配
     * 
     * @param supplierProcess 工序匹配
     * @return 结果
     */
    public int updateSupplierProcess(SupplierProcess supplierProcess);

    /**
     * 批量删除工序匹配
     * 
     * @param ids 需要删除的工序匹配ID
     * @return 结果
     */
    public int deleteSupplierProcessByIds(Long[] ids);

    /**
     * 删除工序匹配信息
     * 
     * @param id 工序匹配ID
     * @return 结果
     */
    public int deleteSupplierProcessById(Long id);
}
