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
import com.fisco.traces.domain.customized.CusPattern;
import com.fisco.traces.service.handle.customized.ICusPatternService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 图案模板Controller
 * 
 * @author fisco
 * @date 2025-05-27
 */
@RestController
@RequestMapping("/traces/pattern")
public class CusPatternController extends BaseController
{
    @Autowired
    private ICusPatternService cusPatternService;

    /**
     * 查询图案模板列表
     */
    @PreAuthorize("@ss.hasPermi('traces:pattern:list')")
    @GetMapping("/list")
    public TableDataInfo list(CusPattern cusPattern)
    {
        startPage();
        List<CusPattern> list = cusPatternService.selectCusPatternList(cusPattern);
        return getDataTable(list);
    }

    /**
     * 导出图案模板列表
     */
    @PreAuthorize("@ss.hasPermi('traces:pattern:export')")
    @Log(title = "图案模板", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusPattern cusPattern)
    {
        List<CusPattern> list = cusPatternService.selectCusPatternList(cusPattern);
        ExcelUtil<CusPattern> util = new ExcelUtil<CusPattern>(CusPattern.class);
        return util.exportExcel(list, "pattern");
    }

    /**
     * 获取图案模板详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:pattern:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(cusPatternService.selectCusPatternById(id));
    }

    /**
     * 新增图案模板
     */
    @PreAuthorize("@ss.hasPermi('traces:pattern:add')")
    @Log(title = "图案模板", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusPattern cusPattern)
    {
        return toAjax(cusPatternService.insertCusPattern(cusPattern));
    }

    /**
     * 修改图案模板
     */
    @PreAuthorize("@ss.hasPermi('traces:pattern:edit')")
    @Log(title = "图案模板", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusPattern cusPattern)
    {
        return toAjax(cusPatternService.updateCusPattern(cusPattern));
    }

    /**
     * 删除图案模板
     */
    @PreAuthorize("@ss.hasPermi('traces:pattern:remove')")
    @Log(title = "图案模板", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(cusPatternService.deleteCusPatternByIds(ids));
    }
}
