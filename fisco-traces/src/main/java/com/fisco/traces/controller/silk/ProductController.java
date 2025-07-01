package com.fisco.traces.controller.silk;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.domain.silk.OperationRecord;
import com.fisco.traces.domain.silk.ProductionInfo;
import com.fisco.traces.domain.silk.TraceTask;
import com.fisco.traces.domain.vo.CropsVo;
import com.fisco.traces.service.handle.silk.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/traces/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/queryCropsList/{deptId}")
    public AjaxResult queryCropsList(@PathVariable Integer deptId){
        return AjaxResult.success(productService.queryCropsList(deptId));
    }

    @GetMapping("/queryRetailerProductList/{deptId}")
    public AjaxResult queryRetailerProductList(@PathVariable Integer deptId){
        return AjaxResult.success(productService.queryRetailerProductList(deptId));
    }

    @GetMapping("/queryRetailerProductListOptions/{deptId}")
    public AjaxResult queryRetailerProductListOptions(@PathVariable Integer deptId){
        return AjaxResult.success(productService.queryRetailerProductListOptions(deptId));
    }

    @GetMapping("/queryOperationByCropsId/{cropsId}")
    public AjaxResult queryOperationByCropsId(@PathVariable String cropsId){
        return AjaxResult.success(productService.queryOperationByCropsId(cropsId));
    }

    @PostMapping("/addTask")
    public AjaxResult addTask(@RequestBody TraceTask traceTask){
        return AjaxResult.success(productService.addTask(traceTask));
    }

    @PostMapping("/updateMachingStatus")
    public AjaxResult updateMachingStatus(@RequestBody  CropsVo cropsVo){
        return AjaxResult.success(productService.updateMachingStatus(cropsVo));
    }

    @PostMapping("/createOperation")
    public AjaxResult createOperation(@RequestBody OperationRecord record){
        Boolean result = productService.createOperation(record);
        if (result) {
            return AjaxResult.success(true);
        } else {
            return AjaxResult.error();
        }
    }

    @PostMapping("/createProductInfo")
    public AjaxResult createProductInfo(@RequestBody ProductionInfo productionInfo){
        Boolean result = productService.createProductInfo(productionInfo);
        if (result) {
            return AjaxResult.success(true);
        } else {
            return AjaxResult.error();
        }
    }

    @GetMapping("/queryTaskByCropsId/{cropsId}")
    public AjaxResult queryTaskByCropsId(@PathVariable("cropsId") String cropsId){
        return AjaxResult.success(productService.queryTaskByCropsId(cropsId));
    }

    @GetMapping("/queryProductInfoByCropsId/{cropsId}")
    public AjaxResult queryProductInfoByCropsId(@PathVariable("cropsId") String cropsId){
        return AjaxResult.success(productService.queryProductInfoByCropsId(cropsId));
    }

    @GetMapping("/updateProductWriteStatus/{cropsId}")
    public AjaxResult updateProductWriteStatus(@PathVariable("cropsId") String cropsId){
        return AjaxResult.success(productService.updateProductWriteStatus(cropsId));
    }

    @GetMapping("/queryTaskList")
    public AjaxResult queryTaskList(){
        return AjaxResult.success(productService.queryTaskList());
    }

    @GetMapping("/productOutFactory/{cropsId}")
    public AjaxResult productOutFactory(@PathVariable("cropsId") String cropsId){
        return AjaxResult.success(productService.productOutFactory(cropsId));
    }
}
