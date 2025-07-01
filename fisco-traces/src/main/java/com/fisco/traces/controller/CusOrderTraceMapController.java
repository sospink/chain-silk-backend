package com.fisco.traces.controller;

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
import com.fisco.traces.domain.CusOrderTraceMap;
import com.fisco.traces.service.ICusOrderTraceMapService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 订单溯源关系Controller
 * 
 * @author fisco
 * @date 2025-06-30
 */
@RestController
@RequestMapping("/traces/orderTraceMap")
public class CusOrderTraceMapController extends BaseController
{
    @Autowired
    private ICusOrderTraceMapService cusOrderTraceMapService;

    /**
     * 查询订单溯源关系列表
     */
    @PreAuthorize("@ss.hasPermi('traces:orderTraceMap:list')")
    @GetMapping("/list")
    public TableDataInfo list(CusOrderTraceMap cusOrderTraceMap)
    {
        startPage();
        List<CusOrderTraceMap> list = cusOrderTraceMapService.selectCusOrderTraceMapList(cusOrderTraceMap);
        return getDataTable(list);
    }

    /**
     * 导出订单溯源关系列表
     */
    @PreAuthorize("@ss.hasPermi('traces:orderTraceMap:export')")
    @Log(title = "订单溯源关系", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusOrderTraceMap cusOrderTraceMap)
    {
        List<CusOrderTraceMap> list = cusOrderTraceMapService.selectCusOrderTraceMapList(cusOrderTraceMap);
        ExcelUtil<CusOrderTraceMap> util = new ExcelUtil<CusOrderTraceMap>(CusOrderTraceMap.class);
        return util.exportExcel(list, "orderTraceMap");
    }

    /**
     * 获取订单溯源关系详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:orderTraceMap:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(cusOrderTraceMapService.selectCusOrderTraceMapById(id));
    }

    /**
     * 新增订单溯源关系
     */
    @PreAuthorize("@ss.hasPermi('traces:orderTraceMap:add')")
    @Log(title = "订单溯源关系", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusOrderTraceMap cusOrderTraceMap)
    {
        return toAjax(cusOrderTraceMapService.insertCusOrderTraceMap(cusOrderTraceMap));
    }

    /**
     * 修改订单溯源关系
     */
    @PreAuthorize("@ss.hasPermi('traces:orderTraceMap:edit')")
    @Log(title = "订单溯源关系", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusOrderTraceMap cusOrderTraceMap)
    {
        return toAjax(cusOrderTraceMapService.updateCusOrderTraceMap(cusOrderTraceMap));
    }

    /**
     * 删除订单溯源关系
     */
    @PreAuthorize("@ss.hasPermi('traces:orderTraceMap:remove')")
    @Log(title = "订单溯源关系", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(cusOrderTraceMapService.deleteCusOrderTraceMapByIds(ids));
    }
}
