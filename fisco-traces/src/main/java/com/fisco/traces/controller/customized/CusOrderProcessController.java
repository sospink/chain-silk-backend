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
import com.fisco.traces.domain.CusOrderProcess;
import com.fisco.traces.service.ICusOrderProcessService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 订单工序分配Controller
 * 
 * @author fisco
 * @date 2025-05-30
 */
@RestController
@RequestMapping("/traces/allocation")
public class CusOrderProcessController extends BaseController
{
    @Autowired
    private ICusOrderProcessService cusOrderProcessService;

    /**
     * 查询订单工序分配列表
     */
    @PreAuthorize("@ss.hasPermi('traces:allocation:list')")
    @GetMapping("/list")
    public TableDataInfo list(CusOrderProcess cusOrderProcess)
    {
        startPage();
        List<CusOrderProcess> list = cusOrderProcessService.selectCusOrderProcessList(cusOrderProcess);
        return getDataTable(list);
    }

    /**
     * 导出订单工序分配列表
     */
    @PreAuthorize("@ss.hasPermi('traces:allocation:export')")
    @Log(title = "订单工序分配", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusOrderProcess cusOrderProcess)
    {
        List<CusOrderProcess> list = cusOrderProcessService.selectCusOrderProcessList(cusOrderProcess);
        ExcelUtil<CusOrderProcess> util = new ExcelUtil<CusOrderProcess>(CusOrderProcess.class);
        return util.exportExcel(list, "allocation");
    }

    /**
     * 获取订单工序分配详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(cusOrderProcessService.selectCusOrderProcessById(id));
    }

    /**
     * 新增订单工序分配
     */
    @PreAuthorize("@ss.hasPermi('traces:allocation:add')")
    @Log(title = "订单工序分配", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusOrderProcess cusOrderProcess)
    {
        return toAjax(cusOrderProcessService.insertCusOrderProcess(cusOrderProcess));
    }

    /**
     * 修改订单工序分配
     */
    @PreAuthorize("@ss.hasPermi('traces:allocation:edit')")
    @Log(title = "订单工序分配", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusOrderProcess cusOrderProcess)
    {
        return toAjax(cusOrderProcessService.updateCusOrderProcess(cusOrderProcess));
    }

    /**
     * 删除订单工序分配
     */
    @PreAuthorize("@ss.hasPermi('traces:allocation:remove')")
    @Log(title = "订单工序分配", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(cusOrderProcessService.deleteCusOrderProcessByIds(ids));
    }

    /**
     * 获取订单工序分配详细信息通过订单ID
     */
    @GetMapping(value = "/detail/{orderId}")
    public AjaxResult getInfoByOrderId(@PathVariable("orderId") String orderId)
    {
        return AjaxResult.success(cusOrderProcessService.getInfoByOrderId(orderId));
    }

    /**
     * 获取订单工序分配详细信息通过零售商部门
     */
    @GetMapping(value = "/getListByDeptName/")
    public TableDataInfo getListByDeptName()
    {
        startPage();
        List<CusOrderProcess> listByDeptName = cusOrderProcessService.getListByDeptName();
        return getDataTable(listByDeptName);
    }



}
