package com.fisco.traces.controller.silk;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.domain.vo.TransportInfoVo;
import com.fisco.traces.service.handle.silk.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 物流厂商管理服务接口
 */
@RestController
@RequestMapping("/traces/driver")
public class DriverController {

    @Autowired
    private DriverService driverService;

    /**
     * 根据司机id查询该司机所参与的运输
     * @param driverId
     * @return
     */
    @GetMapping("/listTransport/{driverId}")
    public AjaxResult listTransport(@PathVariable("driverId") String driverId){
        return AjaxResult.success(driverService.listTransport(driverId));
    }

    /**
     *保存或修改
     * @param transportInfoVo
     * @return
     */
    @PostMapping("/saveAndUpdateTransportInfoToDb")
    public AjaxResult saveAndUpdateTransportInfoToDb(@RequestBody TransportInfoVo transportInfoVo){
        Boolean result = driverService.saveAndUpdateTransportInfoToDb(transportInfoVo);
        if (result) {
            return AjaxResult.success(true);
        } else {
            return AjaxResult.error();
        }
    }

}
