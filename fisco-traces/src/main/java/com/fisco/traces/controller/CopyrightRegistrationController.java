package com.fisco.traces.controller;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.domain.silk.CopyrightRegistration;

import com.fisco.traces.domain.vo.CopyrightVo;
import com.fisco.traces.service.handle.silk.CopyrightRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
    public AjaxResult createCopyrightRegistration(@RequestBody CopyrightVo copyrightVo) {
        Boolean result = copyrightRegistrationService.createCopyrightRegistration(copyrightVo);
        if (result) {
            return AjaxResult.success(true);
        } else {
            return AjaxResult.error();
        }
    }
    @GetMapping("/queryAllCopyrightRegistration")
    public AjaxResult queryAllCopyrightRegistration(){
        return AjaxResult.success(copyrightRegistrationService.queryAllCopyrightRegistration());
    }

    @GetMapping("/queryAllCopyrightRegistrationOptions")
    public AjaxResult queryAllCopyrightRegistrationOptions(){
        return AjaxResult.success(copyrightRegistrationService.queryAllCopyrightRegistrationOptions());
    }

    @GetMapping("/queryCopyrightRegistrationById")
    public AjaxResult queryCopyrightRegistrationById(@RequestParam(value="traceId") String traceId){
        return AjaxResult.success(copyrightRegistrationService.queryCopyrightRegistrationById(traceId));
    }

    @GetMapping("/queryCopyrightRegistrationByIdCard")
    public AjaxResult queryCopyrightRegistrationByIdCard(@RequestParam(value="idCard") String idCard){
        return AjaxResult.success(copyrightRegistrationService.queryCopyrightRegistrationByIdCard(idCard));
    }

}
