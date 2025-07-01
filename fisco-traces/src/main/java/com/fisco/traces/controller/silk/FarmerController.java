package com.fisco.traces.controller.silk;

import com.fisco.common.annotation.RepeatSubmit;
import com.fisco.common.core.controller.BaseController;
import com.fisco.common.core.domain.AjaxResult;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.traces.domain.silk.TraceTransport;
import com.fisco.traces.domain.vo.CropsImageVo;
import com.fisco.traces.domain.vo.WormGrowthVo;
import com.fisco.traces.domain.vo.WormVo;
import com.fisco.traces.service.handle.silk.FarmerService;
import com.fisco.traces.utils.Base64Util;
import com.github.tobato.fastdfs.domain.fdfs.StorePath;
import com.github.tobato.fastdfs.service.FastFileStorageClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.List;

/**
 * 农户管理服务接口
 */
@RestController
@RequestMapping("/traces/farmer")
public class FarmerController extends BaseController {

    @Value("${fdfs.address}")
    private String address;

    @Autowired
    private FarmerService farmerService;
    @Autowired
    private FastFileStorageClient fastFileStorageClient;

    @PostMapping("/addTransport")
    public AjaxResult addTransport(@RequestBody TraceTransport traceTransport){
        return AjaxResult.success(farmerService.addTransport(traceTransport));
    }
    /**
     * @author wx
     * @Date  2020/11/3 0003
     * @Param [deptId]获取部门下的司机
     * @return com.fisco.common.core.domain.AjaxResult
     **/
    @GetMapping("/getAllDriverByDeptId/{deptId}")
    public AjaxResult getAllDriverByDeptId(@PathVariable("deptId") String deptId){
        List<SysUser> list = farmerService.getAllDriverByDeptId(deptId);
        return AjaxResult.success(list);
    }

    @GetMapping("/getFactoryByDeptId/{deptId}")
    public AjaxResult getFactoryByDeptId(@PathVariable("deptId") Integer deptId){
        return AjaxResult.success(farmerService.getFactoryByDeptId(deptId));
    }


    @PostMapping("imageUpload")
    public AjaxResult imageUpload(@RequestBody CropsImageVo cropsImageVo) throws FileNotFoundException {
        String imageBase64 = cropsImageVo.getImageBase64().replace("data:image/jpeg;base64,", "");
        File file = Base64Util.base64ConvertFile(imageBase64);
        StorePath storePath = this.fastFileStorageClient.uploadImageAndCrtThumbImage(new FileInputStream(file),file.length(),"jpg",null);
        return AjaxResult.success(address+storePath.getFullPath());
    }

    /**
     * 添加养蚕初始数据
     *
     * @param wormVo
     * @return
     */
    @PostMapping("/saveCrops")
    @RepeatSubmit
    public AjaxResult saveCrops(@RequestBody WormVo wormVo) {
        Boolean result = farmerService.saveCrops(wormVo);
        if (result) {
            return AjaxResult.success(true);
        } else {
            return AjaxResult.error();
        }
    }

    /**
     * @return com.fisco.common.core.domain.AjaxResult
     * @author steakliu
     * @Date 23:12 2020/10/27 0027
     * @Param [username]
     **/
    @GetMapping("/getCropsByUsername/{username}")
    public AjaxResult getCropsByUsername(@PathVariable("username") String username) {
        return AjaxResult.success(farmerService.getCropsByUsername(username));
    }

    @GetMapping("/queryCropsById/{id}")
    public AjaxResult queryCropsById(@PathVariable("id") String wormId) {
        return AjaxResult.success(farmerService.queryCropsById(wormId));
    }

    @GetMapping("/queryCropsProcessByCropsId/{id}")
    public AjaxResult queryCropsProcessByCropsId(@PathVariable("id") String wormId) {
        return AjaxResult.success(farmerService.queryCropsProcessByCropsId(wormId));
    }

    /**
     * 添加养蚕初始数据
     *
     * @param wormGrowthVo
     * @return
     */
    @PostMapping("/saveCropsGrow")
    @RepeatSubmit
    public AjaxResult saveCropsGrow(@RequestBody WormGrowthVo wormGrowthVo) {
        Boolean result = farmerService.saveCropsGrow(wormGrowthVo);
        if (result) {
            return AjaxResult.success(true);
        } else {
            return AjaxResult.error();
        }
    }

}
