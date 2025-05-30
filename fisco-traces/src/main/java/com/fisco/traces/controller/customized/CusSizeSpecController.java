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
import com.fisco.traces.domain.customized.CusSizeSpec;
import com.fisco.traces.service.handle.customized.ICusSizeSpecService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 尺寸管理Controller
 * 
 * @author fisco
 * @date 2025-05-27
 */
@RestController
@RequestMapping("/traces/spec")
public class CusSizeSpecController extends BaseController
{
    @Autowired
    private ICusSizeSpecService cusSizeSpecService;

    /**
     * 查询尺寸管理列表
     */
    @PreAuthorize("@ss.hasPermi('traces:spec:list')")
    @GetMapping("/list")
    public TableDataInfo list(CusSizeSpec cusSizeSpec)
    {
        startPage();
        List<CusSizeSpec> list = cusSizeSpecService.selectCusSizeSpecList(cusSizeSpec);
        return getDataTable(list);
    }

    /**
     * 导出尺寸管理列表
     */
    @PreAuthorize("@ss.hasPermi('traces:spec:export')")
    @Log(title = "尺寸管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusSizeSpec cusSizeSpec)
    {
        List<CusSizeSpec> list = cusSizeSpecService.selectCusSizeSpecList(cusSizeSpec);
        ExcelUtil<CusSizeSpec> util = new ExcelUtil<CusSizeSpec>(CusSizeSpec.class);
        return util.exportExcel(list, "spec");
    }

    /**
     * 获取尺寸管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:spec:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(cusSizeSpecService.selectCusSizeSpecById(id));
    }

    /**
     * 新增尺寸管理
     */
    @PreAuthorize("@ss.hasPermi('traces:spec:add')")
    @Log(title = "尺寸管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusSizeSpec cusSizeSpec)
    {
        return toAjax(cusSizeSpecService.insertCusSizeSpec(cusSizeSpec));
    }

    /**
     * 修改尺寸管理
     */
    @PreAuthorize("@ss.hasPermi('traces:spec:edit')")
    @Log(title = "尺寸管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusSizeSpec cusSizeSpec)
    {
        return toAjax(cusSizeSpecService.updateCusSizeSpec(cusSizeSpec));
    }

    /**
     * 删除尺寸管理
     */
    @PreAuthorize("@ss.hasPermi('traces:spec:remove')")
    @Log(title = "尺寸管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(cusSizeSpecService.deleteCusSizeSpecByIds(ids));
    }
}
