package com.fisco.traces.controller.silk;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.common.utils.uuid.IdUtils;
import com.fisco.traces.domain.silk.MachingCheckInfo;
import com.fisco.traces.domain.silk.TraceTransport;
import com.fisco.traces.service.handle.silk.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 原料厂商服务管理接口
 */
@RestController
@RequestMapping("/traces/material")
public class MaterialController {
    @Autowired
    private MaterialService materialService;

    @GetMapping("/listCrops/{deptId}")
    public AjaxResult listCrops(@PathVariable("deptId") String deptId){
        return AjaxResult.success(materialService.listCrops(deptId));
    }

    /**
     * @author wx
     * @Date 23:47 2020/11/7 0007
     * @Param [cropsId] 根据农产品id查询原料出库情况
     * @return com.fisco.common.core.domain.AjaxResult
     **/
    @GetMapping("/changeInToOut")
    public AjaxResult changeInToOut(@RequestParam(value="cropsId") String cropsId,@RequestParam(value="factoryId") String factoryId){
        TraceTransport traceTransport=new TraceTransport();
        traceTransport.setCropsId(cropsId);
        traceTransport.setFactoryId(Integer.valueOf(factoryId));
        return AjaxResult.success(materialService.changeInToOut(traceTransport));
    }

    /**
     * 添加物流运输
     * @param traceTransport
     * @return
     */
    @PostMapping("/addTransport")
    public AjaxResult addTransport(@RequestBody TraceTransport traceTransport){
        return AjaxResult.success(materialService.addTransport(traceTransport));
    }

    @PostMapping("/createMaching")
    public AjaxResult createMaching(@RequestBody MachingCheckInfo checkInfo){
        // 初始化ID
        checkInfo.setId(IdUtils.simpleUUID());
        Boolean result = materialService.createMaching(checkInfo);
        if (result) {
            return AjaxResult.success(true);
        } else {
            return AjaxResult.error();
        }
    }
}
