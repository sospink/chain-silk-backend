package com.fisco.traces.controller;

import java.util.List;

import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.RawMaterialPurchase;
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
import com.fisco.traces.domain.CusProcessReport;
import com.fisco.traces.service.ICusProcessReportService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 加工过程管理Controller
 * 
 * @author fisco
 * @date 2025-06-10
 */
@RestController
@RequestMapping("/traces/report")
public class CusProcessReportController extends BaseController
{
    @Autowired
    private ICusProcessReportService cusProcessReportService;

    @Autowired TokenService tokenService;

    /**
     * 查询加工过程管理列表
     */
    @GetMapping("/list")
    public TableDataInfo list(CusProcessReport cusProcessReport)
    {
        startPage();
        List<CusProcessReport> list = cusProcessReportService.selectCusProcessReportList(cusProcessReport);
        return getDataTable(list);
    }


    @GetMapping("/list/userAndOrderId")
    public TableDataInfo listByUserAndOrderId(CusProcessReport cusProcessReport)
    {
        String operator = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getNickName();
        startPage();
        String orderId = cusProcessReport.getOrderId();
        List<CusProcessReport> list = cusProcessReportService.selectCusProcessReportListByUserAndOrderId(orderId,operator);
        return getDataTable(list);
    }

    /**
     * 导出加工过程管理列表
     */
    @PreAuthorize("@ss.hasPermi('traces:report:export')")
    @Log(title = "加工过程管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusProcessReport cusProcessReport)
    {
        List<CusProcessReport> list = cusProcessReportService.selectCusProcessReportList(cusProcessReport);
        ExcelUtil<CusProcessReport> util = new ExcelUtil<CusProcessReport>(CusProcessReport.class);
        return util.exportExcel(list, "report");
    }

    /**
     * 获取加工过程管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:report:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return AjaxResult.success(cusProcessReportService.selectCusProcessReportById(id));
    }

    /**
     * 新增加工过程管理
     */
    // TODO: 工序数据上报管理
    @Log(title = "加工过程管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusProcessReport cusProcessReport)
    {
        String operator = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getNickName();
        cusProcessReport.setOperator(operator);
        return AjaxResult.success(cusProcessReportService.insertCusProcessReport(cusProcessReport));
    }

    /**
     * 修改加工过程管理
     */
    @PreAuthorize("@ss.hasPermi('traces:report:edit')")
    @Log(title = "加工过程管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusProcessReport cusProcessReport)
    {
        return toAjax(cusProcessReportService.updateCusProcessReport(cusProcessReport));
    }

    /**
     * 删除加工过程管理
     */
    @PreAuthorize("@ss.hasPermi('traces:report:remove')")
    @Log(title = "加工过程管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(cusProcessReportService.deleteCusProcessReportByIds(ids));
    }


    // TODO: 原料采购完成接口
    /**
     * 原料采购完成
     */
    @Log(title = "加工过程管理", businessType = BusinessType.INSERT)
    @PostMapping("/completedSupply")
    public AjaxResult rawMaterialSupply(@RequestBody RawMaterialPurchase rawMaterialPurchase)
    {
        return toAjax(cusProcessReportService.insertCusProcessReportByRawMaterialSupply(rawMaterialPurchase));
    }





}
