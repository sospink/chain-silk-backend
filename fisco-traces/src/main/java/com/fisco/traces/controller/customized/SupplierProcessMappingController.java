package com.fisco.traces.controller.customized;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fisco.common.annotation.Log;
import com.fisco.common.core.controller.BaseController;
import com.fisco.common.core.domain.AjaxResult;
import com.fisco.common.enums.BusinessType;
import com.fisco.traces.domain.SupplierProcessMapping;
import com.fisco.traces.service.handle.customized.ISupplierProcessMappingService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * spmappingController
 * 
 * @author fisco
 * @date 2025-05-26
 */
@RestController
@RequestMapping("/traces/spmapping")
public class SupplierProcessMappingController extends BaseController
{
    @Autowired
    private ISupplierProcessMappingService supplierProcessMappingService;

    /**
     * 查询spmapping列表
     */
    @PreAuthorize("@ss.hasPermi('traces:spmapping:list')")
    @GetMapping("/list")
    public TableDataInfo list(SupplierProcessMapping supplierProcessMapping)
    {
        startPage();
        List<SupplierProcessMapping> list = supplierProcessMappingService.selectSupplierProcessMappingList(supplierProcessMapping);
        return getDataTable(list);
    }

    /**
     * 导出spmapping列表
     */
    @PreAuthorize("@ss.hasPermi('traces:spmapping:export')")
    @Log(title = "spmapping", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(SupplierProcessMapping supplierProcessMapping)
    {
        List<SupplierProcessMapping> list = supplierProcessMappingService.selectSupplierProcessMappingList(supplierProcessMapping);
        ExcelUtil<SupplierProcessMapping> util = new ExcelUtil<SupplierProcessMapping>(SupplierProcessMapping.class);
        return util.exportExcel(list, "spmapping");
    }

    /**
     * 获取spmapping详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:spmapping:query')")
    @GetMapping(value = "/{mappingId}")
    public AjaxResult getInfo(@PathVariable("mappingId") String mappingId)
    {
        return AjaxResult.success(supplierProcessMappingService.selectSupplierProcessMappingById(mappingId));
    }

    /**
     * 新增spmapping
     */
    @PreAuthorize("@ss.hasPermi('traces:spmapping:add')")
    @Log(title = "spmapping", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SupplierProcessMapping supplierProcessMapping)
    {
        return toAjax(supplierProcessMappingService.insertSupplierProcessMapping(supplierProcessMapping));
    }

    /**
     * 修改spmapping
     */
    @PreAuthorize("@ss.hasPermi('traces:spmapping:edit')")
    @Log(title = "spmapping", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SupplierProcessMapping supplierProcessMapping)
    {
        return toAjax(supplierProcessMappingService.updateSupplierProcessMapping(supplierProcessMapping));
    }

    /**
     * 删除spmapping
     */
    @PreAuthorize("@ss.hasPermi('traces:spmapping:remove')")
    @Log(title = "spmapping", businessType = BusinessType.DELETE)
	@DeleteMapping("/{mappingIds}")
    public AjaxResult remove(@PathVariable String[] mappingIds)
    {
        return toAjax(supplierProcessMappingService.deleteSupplierProcessMappingByIds(mappingIds));
    }
}
