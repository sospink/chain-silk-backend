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
import com.fisco.traces.domain.customized.CusProcess;
import com.fisco.traces.service.handle.customized.ICusProcessService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 工序信息Controller
 * 
 * @author fisco
 * @date 2025-05-29
 */
@RestController
@RequestMapping("/traces/process")
public class CusProcessController extends BaseController
{
    @Autowired
    private ICusProcessService cusProcessService;

    /**
     * 查询工序信息列表
     */
    @GetMapping("/list")
    public TableDataInfo list(CusProcess cusProcess)
    {
        startPage();
        List<CusProcess> list = cusProcessService.selectCusProcessList(cusProcess);
        return getDataTable(list);
    }

    /**
     * 导出工序信息列表
     */
    @PreAuthorize("@ss.hasPermi('traces:process:export')")
    @Log(title = "工序信息", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusProcess cusProcess)
    {
        List<CusProcess> list = cusProcessService.selectCusProcessList(cusProcess);
        ExcelUtil<CusProcess> util = new ExcelUtil<CusProcess>(CusProcess.class);
        return util.exportExcel(list, "process");
    }

    /**
     * 获取工序信息详细信息
     */
    @GetMapping(value = "/{processId}")
    public AjaxResult getInfo(@PathVariable("processId") String processId)
    {
        return AjaxResult.success(cusProcessService.selectCusProcessById(processId));
    }

    /**
     * 新增工序信息
     */
    @PreAuthorize("@ss.hasPermi('traces:process:add')")
    @Log(title = "工序信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusProcess cusProcess)
    {
        return toAjax(cusProcessService.insertCusProcess(cusProcess));
    }

    /**
     * 修改工序信息
     */
    @PreAuthorize("@ss.hasPermi('traces:process:edit')")
    @Log(title = "工序信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusProcess cusProcess)
    {
        return toAjax(cusProcessService.updateCusProcess(cusProcess));
    }

    /**
     * 删除工序信息
     */
    @PreAuthorize("@ss.hasPermi('traces:process:remove')")
    @Log(title = "工序信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{processIds}")
    public AjaxResult remove(@PathVariable String[] processIds)
    {
        return toAjax(cusProcessService.deleteCusProcessByIds(processIds));
    }

    /**
     * 查询供应商的工序列表
     * @return
     */
    @GetMapping("/supplier/list")
    public TableDataInfo getProcessSupplierList()
    {
        startPage();
        List<CusProcess> list = cusProcessService.selectCusProcessListBySupplierName();
        return getDataTable(list);
    }

    /**
     * 查询供应商已完成的工序列表
     * @return
     */
    @GetMapping("/supplier/list/hasFinish")
    public TableDataInfo getProcessSupplierListDescOverStatus()
    {
        startPage();
        List<CusProcess> list = cusProcessService.selectProcessSupplierListDescOverStatus();
        return getDataTable(list);
    }

    /**
     * 是否为原料厂商角色
     * @return
     */
    @GetMapping("/isRawMaterial")
    public AjaxResult getIsRawMaterial()
    {
        return cusProcessService.getIsRawMaterial();
    }

    /**
     * 通过订单ID查询运输溯源信息
     */
    @GetMapping("/traceTransportInfo/{orderId}")
    public AjaxResult getTraceTransportInfoByOrderId(@PathVariable("orderId") String orderId)
    {
        return AjaxResult.success(cusProcessService.selectTraceTransportInfoByOrderId(orderId));
    }

    /**
     * 查询织造状态中的工序列表
     */
    @GetMapping("/getWeavingStatusList")
    public TableDataInfo getWeavingStatusList()
    {
        startPage();
        List<CusProcess> weavingStatusList = cusProcessService.getWeavingStatusList();
        return getDataTable(weavingStatusList);
    }

    /**
     * 查询印染状态中的工序列表
     */
    @GetMapping("/getPrintStatusList")
    public TableDataInfo getPrintStatusList()
    {
        startPage();
        List<CusProcess> printStatusList = cusProcessService.getPrintStatusList();
        return getDataTable(printStatusList);
    }

    /**
     * 查询缝制状态中的工序列表
     */
    @GetMapping("/getSeamStatusList")
    public TableDataInfo getSeamStatusList()
    {
        startPage();
        List<CusProcess> seamStatusList = cusProcessService.getSeamStatusList();
        return getDataTable(seamStatusList);
    }


    /**
     * 查询包装状态中的工序列表
     */
    @GetMapping("/getPackageStatusList")
    public TableDataInfo getPackageStatusList()
    {
        startPage();
        List<CusProcess> packageStatusList = cusProcessService.getPackageStatusList();
        return getDataTable(packageStatusList);
    }

    /**
     *  查询原料是否出库
     */
    @GetMapping("/getRawMaterialIsOutFactory/{traceId}")
    public AjaxResult getRawMaterialIsOutFactory(@PathVariable(value = "traceId") String traceId)
    {
        return AjaxResult.success(cusProcessService.getRawMaterialIsOutFactory(traceId));

    }

}
