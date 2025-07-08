package com.fisco.traces.controller.customized;


import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.service.TraceProcessService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chain/data")
public class DataScreenController {

    @Autowired
    private TraceProcessService traceProcessService;

    /**
     * 查询实时订单的数量
     */
    @GetMapping("/orderCount")
    public AjaxResult getOrderCount() {
        return AjaxResult.success(traceProcessService.getOrderCount());
    }


    @GetMapping("/orderListNew")
    public AjaxResult getOrderListNew() {
        return AjaxResult.success(traceProcessService.getOrderListNew());
    }

    
}
