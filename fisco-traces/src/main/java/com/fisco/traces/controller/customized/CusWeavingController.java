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
import com.fisco.traces.domain.customized.CusWeaving;
import com.fisco.traces.service.handle.customized.ICusWeavingService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 织造工艺Controller
 * 
 * @author fisco
 * @date 2025-05-27
 */
@RestController
@RequestMapping("/traces/weaving")
public class CusWeavingController extends BaseController
{
    @Autowired
    private ICusWeavingService cusWeavingService;

    /**
     * 查询织造工艺列表
     */
    @PreAuthorize("@ss.hasPermi('traces:weaving:list')")
    @GetMapping("/list")
    public TableDataInfo list(CusWeaving cusWeaving)
    {
        startPage();
        List<CusWeaving> list = cusWeavingService.selectCusWeavingList(cusWeaving);
        return getDataTable(list);
    }

    /**
     * 导出织造工艺列表
     */
    @PreAuthorize("@ss.hasPermi('traces:weaving:export')")
    @Log(title = "织造工艺", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusWeaving cusWeaving)
    {
        List<CusWeaving> list = cusWeavingService.selectCusWeavingList(cusWeaving);
        ExcelUtil<CusWeaving> util = new ExcelUtil<CusWeaving>(CusWeaving.class);
        return util.exportExcel(list, "weaving");
    }

    /**
     * 获取织造工艺详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:weaving:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(cusWeavingService.selectCusWeavingById(id));
    }

    /**
     * 新增织造工艺
     */
    @PreAuthorize("@ss.hasPermi('traces:weaving:add')")
    @Log(title = "织造工艺", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusWeaving cusWeaving)
    {
        return toAjax(cusWeavingService.insertCusWeaving(cusWeaving));
    }

    /**
     * 修改织造工艺
     */
    @PreAuthorize("@ss.hasPermi('traces:weaving:edit')")
    @Log(title = "织造工艺", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusWeaving cusWeaving)
    {
        return toAjax(cusWeavingService.updateCusWeaving(cusWeaving));
    }

    /**
     * 删除织造工艺
     */
    @PreAuthorize("@ss.hasPermi('traces:weaving:remove')")
    @Log(title = "织造工艺", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(cusWeavingService.deleteCusWeavingByIds(ids));
    }
}
