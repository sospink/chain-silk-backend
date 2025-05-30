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
import com.fisco.traces.domain.customized.CusMaterial;
import com.fisco.traces.service.handle.customized.ICusMaterialService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 丝绸材质Controller
 * 
 * @author fisco
 * @date 2025-05-27
 */
@RestController
@RequestMapping("/traces/material")
public class CusMaterialController extends BaseController
{
    @Autowired
    private ICusMaterialService cusMaterialService;

    /**
     * 查询丝绸材质列表
     */
    @PreAuthorize("@ss.hasPermi('traces:material:list')")
    @GetMapping("/list")
    public TableDataInfo list(CusMaterial cusMaterial)
    {
        startPage();
        List<CusMaterial> list = cusMaterialService.selectCusMaterialList(cusMaterial);
        return getDataTable(list);
    }

    /**
     * 导出丝绸材质列表
     */
    @PreAuthorize("@ss.hasPermi('traces:material:export')")
    @Log(title = "丝绸材质", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusMaterial cusMaterial)
    {
        List<CusMaterial> list = cusMaterialService.selectCusMaterialList(cusMaterial);
        ExcelUtil<CusMaterial> util = new ExcelUtil<CusMaterial>(CusMaterial.class);
        return util.exportExcel(list, "material");
    }

    /**
     * 获取丝绸材质详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:material:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(cusMaterialService.selectCusMaterialById(id));
    }

    /**
     * 新增丝绸材质
     */
    @PreAuthorize("@ss.hasPermi('traces:material:add')")
    @Log(title = "丝绸材质", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusMaterial cusMaterial)
    {
        return toAjax(cusMaterialService.insertCusMaterial(cusMaterial));
    }

    /**
     * 修改丝绸材质
     */
    @PreAuthorize("@ss.hasPermi('traces:material:edit')")
    @Log(title = "丝绸材质", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusMaterial cusMaterial)
    {
        return toAjax(cusMaterialService.updateCusMaterial(cusMaterial));
    }

    /**
     * 删除丝绸材质
     */
    @PreAuthorize("@ss.hasPermi('traces:material:remove')")
    @Log(title = "丝绸材质", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(cusMaterialService.deleteCusMaterialByIds(ids));
    }
}
