package com.fisco.traces.controller;

import java.util.List;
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
import com.fisco.traces.domain.CusTrans;
import com.fisco.traces.service.ICusTransService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 区块链交易记录信息Controller
 * 
 * @author fisco
 * @date 2025-06-11
 */
@RestController
@RequestMapping("/traces/trans")
public class CusTransController extends BaseController
{
    @Autowired
    private ICusTransService cusTransService;

    /**
     * 获取区块链交易记录信息详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return AjaxResult.success(cusTransService.selectCusTransById(id));
    }

    /**
     * 新增区块链交易记录信息
     */
    @PreAuthorize("@ss.hasPermi('traces:trans:add')")
    @Log(title = "区块链交易记录信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusTrans cusTrans)
    {
        return toAjax(cusTransService.insertCusTrans(cusTrans));
    }

    /**
     * 获取区块链交易记录信息详细信息
     */
    @GetMapping(value = "/queryAll/{id}")
    public AjaxResult getOrderAllTrans(@PathVariable("id") String id)
    {
        return AjaxResult.success(cusTransService.getOrderAllTrans(id));
    }


}
