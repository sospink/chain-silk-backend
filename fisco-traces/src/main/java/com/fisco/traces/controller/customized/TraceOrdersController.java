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
import com.fisco.traces.domain.TraceOrders;
import com.fisco.traces.service.handle.customized.ITraceOrdersService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * ordersController
 * 
 * @author fisco
 * @date 2025-05-26
 */
@RestController
@RequestMapping("/traces/orders")
public class TraceOrdersController extends BaseController
{
    @Autowired
    private ITraceOrdersService traceOrdersService;

    /**
     * 查询orders列表
     */
    @GetMapping("/list")
    public TableDataInfo list(TraceOrders traceOrders)
    {
        startPage();
        List<TraceOrders> list = traceOrdersService.selectTraceOrdersList(traceOrders);
        return getDataTable(list);
    }

    /**
     * 导出orders列表
     */
    @PreAuthorize("@ss.hasPermi('traces:orders:export')")
    @Log(title = "orders", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(TraceOrders traceOrders)
    {
        List<TraceOrders> list = traceOrdersService.selectTraceOrdersList(traceOrders);
        ExcelUtil<TraceOrders> util = new ExcelUtil<TraceOrders>(TraceOrders.class);
        return util.exportExcel(list, "orders");
    }

    /**
     * 获取orders详细信息
     */
    @GetMapping(value = "/{orderId}")
    public AjaxResult getInfo(@PathVariable("orderId") String orderId)
    {
        return AjaxResult.success(traceOrdersService.selectTraceOrdersById(orderId));
    }

    /**
     * 新增orders
     */
    @Log(title = "orders", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TraceOrders traceOrders)
    {
        return toAjax(traceOrdersService.insertTraceOrders(traceOrders));
    }

    /**
     * 修改orders
     */
    @PreAuthorize("@ss.hasPermi('traces:orders:edit')")
    @Log(title = "orders", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TraceOrders traceOrders)
    {
        return toAjax(traceOrdersService.updateTraceOrders(traceOrders));
    }

    /**
     * 删除orders
     */
    @PreAuthorize("@ss.hasPermi('traces:orders:remove')")
    @Log(title = "orders", businessType = BusinessType.DELETE)
	@DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable String[] orderIds)
    {
        return toAjax(traceOrdersService.deleteTraceOrdersByIds(orderIds));
    }


    @GetMapping(value = "/user/list/{userId}")
    public AjaxResult selectTraceOrdersByUserId(@PathVariable("userId") Integer userId) {
        return AjaxResult.success(traceOrdersService.selectTraceOrdersByUserId(userId));
    }


    @GetMapping("/supplier/list")
    public TableDataInfo selectOrderListBySupplierName()
    {
        startPage();
        List<TraceOrders> traceOrdersList = traceOrdersService.selectOrderListBySupplierName();
        return getDataTable(traceOrdersList);
    }


    /**
     * 根据订单ID查询智慧生产所有的信息
     */

    @GetMapping("/product/chain/{orderId}")
    public AjaxResult selectSmartProductInfoByOrderId(@PathVariable(value = "orderId") String orderId) {
        return AjaxResult.success(traceOrdersService.selectSmartProductInfoByOrderId(orderId));
    }



    /**
     * 根据订单ID查询智慧生产所有的信息
     */

    @GetMapping("/listByUserId")
    public TableDataInfo selectTraceOrderListByUserId() {
        startPage();
        List<TraceOrders> traceOrdersList = traceOrdersService.selectTraceOrderListByUserId();
        return getDataTable(traceOrdersList);
    }

    /**
     * 获取最新订单溯源详细信息
     */
    @GetMapping(value = "/latest")
    public AjaxResult getLatestOrder()
    {
        return AjaxResult.success(traceOrdersService.getLatestOrder());
    }
}
