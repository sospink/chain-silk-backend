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
import com.fisco.traces.domain.SupplierProcess;
import com.fisco.traces.service.handle.customized.ISupplierProcessService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 工序匹配Controller
 * 
 * @author fisco
 * @date 2025-05-29
 */
@RestController
@RequestMapping("/traces/matching")
public class SupplierProcessController extends BaseController
{
    @Autowired
    private ISupplierProcessService supplierProcessService;

    /**
     * 查询工序匹配列表
     */
    @PreAuthorize("@ss.hasPermi('traces:matching:list')")
    @GetMapping("/list")
    public TableDataInfo list(SupplierProcess supplierProcess)
    {
        startPage();
        List<SupplierProcess> list = supplierProcessService.selectSupplierProcessList(supplierProcess);
        return getDataTable(list);
    }

    /**
     * 导出工序匹配列表
     */
    @PreAuthorize("@ss.hasPermi('traces:matching:export')")
    @Log(title = "工序匹配", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(SupplierProcess supplierProcess)
    {
        List<SupplierProcess> list = supplierProcessService.selectSupplierProcessList(supplierProcess);
        ExcelUtil<SupplierProcess> util = new ExcelUtil<SupplierProcess>(SupplierProcess.class);
        return util.exportExcel(list, "matching");
    }

    /**
     * 获取工序匹配详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:matching:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(supplierProcessService.selectSupplierProcessById(id));
    }

    /**
     * 新增工序匹配
     */
    @PreAuthorize("@ss.hasPermi('traces:matching:add')")
    @Log(title = "工序匹配", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SupplierProcess supplierProcess)
    {
        return toAjax(supplierProcessService.insertSupplierProcess(supplierProcess));
    }

    /**
     * 修改工序匹配
     */
    @PreAuthorize("@ss.hasPermi('traces:matching:edit')")
    @Log(title = "工序匹配", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SupplierProcess supplierProcess)
    {
        return toAjax(supplierProcessService.updateSupplierProcess(supplierProcess));
    }

    /**
     * 删除工序匹配
     */
    @PreAuthorize("@ss.hasPermi('traces:matching:remove')")
    @Log(title = "工序匹配", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(supplierProcessService.deleteSupplierProcessByIds(ids));
    }
}
