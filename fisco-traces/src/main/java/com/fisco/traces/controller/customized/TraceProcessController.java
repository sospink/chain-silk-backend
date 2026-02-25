package com.fisco.traces.controller.customized;


import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.service.TraceProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chain/process/")
public class TraceProcessController {

    @Autowired
    private TraceProcessService traceProcessService;

    /**
     * 查询链上订单的溯源信息
     */
    @GetMapping("/queryChainOrderTraceInfo/{orderId}")
    public AjaxResult queryChainOrderTraceInfo(@PathVariable(value = "orderId") String orderId){
        return AjaxResult.success(traceProcessService.queryChainOrderTraceInfo(orderId));
    }

    /**
     * 查询链上订单的原料采购溯源信息
     */
    @GetMapping("/queryRawMaterialTraceInfo/{orderId}")
    public AjaxResult queryRawMaterialTraceInfo(@PathVariable(value = "orderId") String orderId){
        return AjaxResult.success(traceProcessService.queryRawMaterialTraceInfo(orderId));
    }

    /**
     * 查询链上订单的织造工序溯源信息
     */
    @GetMapping("/queryWeavingTraceInfo/{orderId}")
    public AjaxResult queryOrderProcessWeavingTraceInfo(@PathVariable(value = "orderId") String orderId){
        return AjaxResult.success(traceProcessService.queryOrderProcessWeavingTraceInfo(orderId));
    }

    /**
     * 查询链上订单的印染工序溯源信息
     */

    @GetMapping("/queryPrintTraceInfo/{orderId}")
    public AjaxResult queryOrderProcessPrintTraceInfo(@PathVariable(value = "orderId") String orderId){
        return AjaxResult.success(traceProcessService.queryOrderProcessPrintTraceInfo(orderId));
    }
    /**
     * 查询链上订单的缝制工序溯源信息
     */
    @GetMapping("/querySeamTraceInfo/{orderId}")
    public AjaxResult queryOrderProcessSeamTraceInfo(@PathVariable(value = "orderId") String orderId){
        return AjaxResult.success(traceProcessService.queryOrderProcessSeamTraceInfo(orderId));
    }

    /**
     * 查询链上订单的包装工序溯源信息
     */
    @GetMapping("/queryPackageTraceInfo/{orderId}")
    public AjaxResult queryOrderProcessPackageTraceInfo(@PathVariable(value = "orderId") String orderId){
        return AjaxResult.success(traceProcessService.queryOrderProcessPackageTraceInfo(orderId));
    }

    @GetMapping("/queryAllProcessStatus/{orderId}")
    public AjaxResult queryAllProcessStatus(@PathVariable(value = "orderId") String orderId){
        return AjaxResult.success(traceProcessService.queryAllProcessStatus(orderId));
    }

    /**
     * 确认发货
     */
    @PostMapping("/delivery/{orderId}")
    public AjaxResult delivery(@PathVariable(value = "orderId") String orderId){
        return AjaxResult.success(traceProcessService.delivery(orderId));
    }

    /**
     * 根据订单ID查询溯源ID
     */
    @GetMapping("/traceId/{orderId}")
    public AjaxResult getTraceIdByOrderId(@PathVariable(value = "orderId") String orderId){
        return AjaxResult.success(traceProcessService.getTraceIdByOrderId(orderId));
    }

    /**
     * 查询溯源时查询所有的工序溯源
     */
    @GetMapping("/allTrace/{traceId}")
    public AjaxResult getProcessAllTraceByOrderId(@PathVariable(value = "traceId") String traceId){
        try {
            return AjaxResult.success(traceProcessService.getProcessAllTraceByOrderId(traceId));
        } catch (RuntimeException e) {
            // 捕获业务异常，返回错误信息
            return AjaxResult.error(404, e.getMessage());
        } catch (Exception e) {
            // 捕获其他异常，返回通用错误信息
            return AjaxResult.error(500, "查询工序溯源信息失败，请稍后重试");
        }
    }

    /**
     * Kuhn-Munkres算法最优匹配调度
     */
    @GetMapping("/Kuhn-Munkres")
    public AjaxResult getKuhnMunkres(){
        return AjaxResult.success(traceProcessService.queryByKuhnMunkres());
    }

    /**
     * 查询当前部门的工序状态
     */
    @GetMapping("/querySupplierStatus")
    public AjaxResult querySupplierStatus(){
        return AjaxResult.success(traceProcessService.querySupplierStatus());
    }

}

