package com.fisco.traces.controller.customized;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fisco.common.core.controller.BaseController;
import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.service.ICusOrderNoticeService;

/**
 * 订单通知Controller
 * 
 * @author fisco
 * @date 2025-06-11
 */
@RestController
@RequestMapping("/traces/notice")
public class CusOrderNoticeController extends BaseController
{
    @Autowired
    private ICusOrderNoticeService cusOrderNoticeService;

    /**
     * 根据部门获取最新的订单详细信息
     */
    @GetMapping(value = "/newOrder")
    public AjaxResult getNewOrderByDeptName()
    {
        return AjaxResult.success(cusOrderNoticeService.getNewOrderByDeptName());
    }

    /**
     *
     */
}
