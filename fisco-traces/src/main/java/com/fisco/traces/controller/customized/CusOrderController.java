package com.fisco.traces.controller.customized;

import java.util.List;

import com.fisco.traces.domain.CusProduct;
import com.fisco.traces.domain.OrderRequestParams;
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
import com.fisco.traces.domain.customized.CusOrder;
import com.fisco.traces.service.handle.customized.ICusOrderService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 定制订单Controller
 * 
 * @author fisco
 * @date 2025-05-27
 */
@RestController
@RequestMapping("/traces/order")
public class CusOrderController extends BaseController
{
    @Autowired
    private ICusOrderService cusOrderService;

    /**
     * 查询定制订单列表
     */
    @PreAuthorize("@ss.hasPermi('traces:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(CusOrder cusOrder)
    {
        startPage();
        List<CusOrder> list = cusOrderService.selectCusOrderList(cusOrder);
        return getDataTable(list);
    }

    /**
     * 导出定制订单列表
     */
    @PreAuthorize("@ss.hasPermi('traces:order:export')")
    @Log(title = "定制订单", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusOrder cusOrder)
    {
        List<CusOrder> list = cusOrderService.selectCusOrderList(cusOrder);
        ExcelUtil<CusOrder> util = new ExcelUtil<CusOrder>(CusOrder.class);
        return util.exportExcel(list, "order");
    }

    /**
     * 获取定制订单详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(cusOrderService.selectCusOrderById(id));
    }

    /**
     * 新增定制订单
     */
    @Log(title = "定制订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OrderRequestParams orderRequestParams)
    {
        return AjaxResult.success(cusOrderService.insertCusOrder(orderRequestParams));
    }

    /**
     * 修改定制订单
     */
    @PreAuthorize("@ss.hasPermi('traces:order:edit')")
    @Log(title = "定制订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusOrder cusOrder)
    {
        return toAjax(cusOrderService.updateCusOrder(cusOrder));
    }

    /**
     * 删除定制订单
     */
    @PreAuthorize("@ss.hasPermi('traces:order:remove')")
    @Log(title = "定制订单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(cusOrderService.deleteCusOrderByIds(ids));
    }


    @PostMapping("/processList/{orderId}")
    public AjaxResult selectOrderProcessList(@PathVariable("orderId") String orderId)
    {
        return AjaxResult.success(cusOrderService.selectOrderProcessList(orderId));
    }

    /**
     * 立即购买生成订单
     */
    @Log(title = "立即购买生成订单", businessType = BusinessType.INSERT)
    @PostMapping("/buyOrder")
    public AjaxResult buyOrder(@RequestBody CusProduct cusProduct)
    {
        return AjaxResult.success(cusOrderService.insertCusOrderByBuyGenerate(cusProduct));
    }

    /**
     * 查询零售商已经发货状态
     */
    @GetMapping("/getOrderStatus/{orderId}")
    public AjaxResult getOrderStatus(@PathVariable(value = "orderId") String orderId)
    {
        return AjaxResult.success(cusOrderService.getOrderStatus(orderId));
    }
}
