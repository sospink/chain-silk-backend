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
import com.fisco.traces.domain.customized.CusCraft;
import com.fisco.traces.service.handle.customized.ICusCraftService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 工艺Controller
 * 
 * @author fisco
 * @date 2025-05-27
 */
@RestController
@RequestMapping("/traces/craft")
public class CusCraftController extends BaseController
{
    @Autowired
    private ICusCraftService cusCraftService;

    /**
     * 查询工艺列表
     */
    @PreAuthorize("@ss.hasPermi('traces:craft:list')")
    @GetMapping("/list")
    public TableDataInfo list(CusCraft cusCraft)
    {
        startPage();
        List<CusCraft> list = cusCraftService.selectCusCraftList(cusCraft);
        return getDataTable(list);
    }

    /**
     * 导出工艺列表
     */
    @PreAuthorize("@ss.hasPermi('traces:craft:export')")
    @Log(title = "工艺", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusCraft cusCraft)
    {
        List<CusCraft> list = cusCraftService.selectCusCraftList(cusCraft);
        ExcelUtil<CusCraft> util = new ExcelUtil<CusCraft>(CusCraft.class);
        return util.exportExcel(list, "craft");
    }

    /**
     * 获取工艺详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:craft:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(cusCraftService.selectCusCraftById(id));
    }

    /**
     * 新增工艺
     */
    @PreAuthorize("@ss.hasPermi('traces:craft:add')")
    @Log(title = "工艺", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusCraft cusCraft)
    {
        return toAjax(cusCraftService.insertCusCraft(cusCraft));
    }

    /**
     * 修改工艺
     */
    @PreAuthorize("@ss.hasPermi('traces:craft:edit')")
    @Log(title = "工艺", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusCraft cusCraft)
    {
        return toAjax(cusCraftService.updateCusCraft(cusCraft));
    }

    /**
     * 删除工艺
     */
    @PreAuthorize("@ss.hasPermi('traces:craft:remove')")
    @Log(title = "工艺", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        return toAjax(cusCraftService.deleteCusCraftByIds(ids));
    }
}
