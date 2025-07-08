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
import com.fisco.traces.domain.customized.CusOrderTrace;
import com.fisco.traces.service.handle.customized.ICusOrderTraceService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 订单溯源Controller
 * 
 * @author fisco
 * @date 2025-05-27
 */
@RestController
@RequestMapping("/traces/trace")
public class CusOrderTraceController extends BaseController
{
    @Autowired
    private ICusOrderTraceService cusOrderTraceService;

    /**
     * 查询订单溯源列表
     */
    @PreAuthorize("@ss.hasPermi('traces:trace:list')")
    @GetMapping("/list")
    public TableDataInfo list(CusOrderTrace cusOrderTrace)
    {
        startPage();
        List<CusOrderTrace> list = cusOrderTraceService.selectCusOrderTraceList(cusOrderTrace);
        return getDataTable(list);
    }

    /**
     * 导出订单溯源列表
     */
    @PreAuthorize("@ss.hasPermi('traces:trace:export')")
    @Log(title = "订单溯源", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusOrderTrace cusOrderTrace)
    {
        List<CusOrderTrace> list = cusOrderTraceService.selectCusOrderTraceList(cusOrderTrace);
        ExcelUtil<CusOrderTrace> util = new ExcelUtil<CusOrderTrace>(CusOrderTrace.class);
        return util.exportExcel(list, "trace");
    }

    /**
     * 获取订单溯源详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:trace:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(cusOrderTraceService.selectCusOrderTraceById(id));
    }

    /**
     * 新增订单溯源
     */
    @PreAuthorize("@ss.hasPermi('traces:trace:add')")
    @Log(title = "订单溯源", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusOrderTrace cusOrderTrace)
    {
        return toAjax(cusOrderTraceService.insertCusOrderTrace(cusOrderTrace));
    }

    /**
     * 修改订单溯源
     */
    @PreAuthorize("@ss.hasPermi('traces:trace:edit')")
    @Log(title = "订单溯源", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusOrderTrace cusOrderTrace)
    {
        return toAjax(cusOrderTraceService.updateCusOrderTrace(cusOrderTrace));
    }

    /**
     * 删除订单溯源
     */
    @PreAuthorize("@ss.hasPermi('traces:trace:remove')")
    @Log(title = "订单溯源", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(cusOrderTraceService.deleteCusOrderTraceByIds(ids));
    }




}
