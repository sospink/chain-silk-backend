package com.fisco.traces.controller;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.domain.silk.CopyrightRegistration;

import com.fisco.traces.domain.vo.CopyrightVo;
import com.fisco.traces.service.handle.silk.CopyrightRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.NoSuchAlgorithmException;

@RestController
@RequestMapping("/traces/copyrightRegistration")
public class CopyrightRegistrationController {

    @Autowired
    private CopyrightRegistrationService copyrightRegistrationService;

    @PostMapping("/updateCopyrightRegistrationStatus")
    public AjaxResult updateCopyrightRegistrationStatus(@RequestBody CopyrightRegistration copyrightRegistration) throws NoSuchAlgorithmException {
        Boolean result = copyrightRegistrationService.updateCopyrightRegistrationStatus(copyrightRegistration);
        if (result) {
            return AjaxResult.success(true);
        } else {
            return AjaxResult.error();
        }
    }

    @PostMapping("/createCopyrightRegistration")
    public AjaxResult createCopyrightRegistration(@ModelAttribute CopyrightVo copyrightVo){
        System.out.println(copyrightVo);
        Boolean result = copyrightRegistrationService.createCopyrightRegistration(copyrightVo);
        if (result) {
            return AjaxResult.success(true);
        } else {
            return AjaxResult.error();
        }
    }
//
    @GetMapping("/queryAllCopyrightRegistration")
    public AjaxResult queryAllCopyrightRegistration(){
        return AjaxResult.success(copyrightRegistrationService.queryAllCopyrightRegistration());
    }

    @GetMapping("/queryAllCopyrightRegistrationOptions")
    public AjaxResult queryAllCopyrightRegistrationOptions(){
        return AjaxResult.success(copyrightRegistrationService.queryAllCopyrightRegistrationOptions());
    }
//
//    @GetMapping("/queryBlockTraceByTraceId")
//    public AjaxResult queryBlockTraceByTraceId(@RequestParam(value="traceId") String traceId,@RequestParam(value="userName") String userName){
//        return AjaxResult.success(retailerService.queryBlockTraceByTraceId(traceId,userName));
//    }

}
