package com.fisco.traces.controller.silk;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.domain.silk.RetailerReceiveInfo;
import com.fisco.traces.domain.silk.TraceTransport;
import com.fisco.traces.service.handle.silk.RetailerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/traces/retailer")
public class RetailerController {

    @Autowired
    private RetailerService retailerService;

    @PostMapping("/updateReceiveStatus")
    public AjaxResult updateReceiveStatus(@RequestBody TraceTransport traceTransport){
        return AjaxResult.success(retailerService.updateReceiveStatus(traceTransport));
    }

    @PostMapping("/createRetailerReceive")
    public AjaxResult createRetailerReceive(@RequestBody RetailerReceiveInfo retailerReceiveInfo){
        Boolean result = retailerService.createRetailerReceive(retailerReceiveInfo);
        if (result) {
            return AjaxResult.success(true);
        } else {
            return AjaxResult.error();
        }
    }

    @GetMapping("/queryRetailerReceiveByCropsId/{cropsId}")
    public AjaxResult queryRetailerReceiveByCropsId(@PathVariable("cropsId") String cropsId){
        return AjaxResult.success(retailerService.queryRetailerReceiveByCropsId(cropsId));
    }

    @GetMapping("/queryBlockTraceByTraceId")
    public AjaxResult queryBlockTraceByTraceId(@RequestParam(value="traceId") String traceId,@RequestParam(value="userName") String userName){
        return AjaxResult.success(retailerService.queryBlockTraceByTraceId(traceId,userName));
    }

}
