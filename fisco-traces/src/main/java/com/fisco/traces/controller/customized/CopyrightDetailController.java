package com.fisco.traces.controller.customized;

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
import com.fisco.traces.domain.CopyrightDetail;
import com.fisco.traces.service.ICopyrightDetailService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 版权详细Controller
 * 
 * @author fisco
 * @date 2025-06-13
 */
@RestController
@RequestMapping("/traces/copyright_detail")
public class CopyrightDetailController extends BaseController
{
    @Autowired
    private ICopyrightDetailService copyrightDetailService;

    /**
     * 查询版权详细列表
     */
    @PreAuthorize("@ss.hasPermi('traces:copyright_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(CopyrightDetail copyrightDetail)
    {
        startPage();
        List<CopyrightDetail> list = copyrightDetailService.selectCopyrightDetailList(copyrightDetail);
        return getDataTable(list);
    }

    /**
     * 导出版权详细列表
     */
    @PreAuthorize("@ss.hasPermi('traces:copyright_detail:export')")
    @Log(title = "版权详细", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CopyrightDetail copyrightDetail)
    {
        List<CopyrightDetail> list = copyrightDetailService.selectCopyrightDetailList(copyrightDetail);
        ExcelUtil<CopyrightDetail> util = new ExcelUtil<CopyrightDetail>(CopyrightDetail.class);
        return util.exportExcel(list, "copyright_detail");
    }

    /**
     * 获取版权详细详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:copyright_detail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(copyrightDetailService.selectCopyrightDetailById(id));
    }

    /**
     * 新增版权详细
     */
    @PreAuthorize("@ss.hasPermi('traces:copyright_detail:add')")
    @Log(title = "版权详细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CopyrightDetail copyrightDetail)
    {
        return toAjax(copyrightDetailService.insertCopyrightDetail(copyrightDetail));
    }

    /**
     * 修改版权详细
     */
    @PreAuthorize("@ss.hasPermi('traces:copyright_detail:edit')")
    @Log(title = "版权详细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CopyrightDetail copyrightDetail)
    {
        return toAjax(copyrightDetailService.updateCopyrightDetail(copyrightDetail));
    }

    /**
     * 删除版权详细
     */
    @PreAuthorize("@ss.hasPermi('traces:copyright_detail:remove')")
    @Log(title = "版权详细", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(copyrightDetailService.deleteCopyrightDetailByIds(ids));
    }



}
