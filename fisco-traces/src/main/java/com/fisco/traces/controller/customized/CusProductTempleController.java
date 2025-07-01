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
import com.fisco.traces.domain.CusProductTemple;
import com.fisco.traces.service.ICusProductTempleService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 商品模版Controller
 * 
 * @author fisco
 * @date 2025-06-13
 */
@RestController
@RequestMapping("/traces/temple")
public class CusProductTempleController extends BaseController
{
    @Autowired
    private ICusProductTempleService cusProductTempleService;

    /**
     * 查询商品模版列表
     */
    @PreAuthorize("@ss.hasPermi('traces:temple:list')")
    @GetMapping("/list")
    public TableDataInfo list(CusProductTemple cusProductTemple)
    {
        startPage();
        List<CusProductTemple> list = cusProductTempleService.selectCusProductTempleList(cusProductTemple);
        return getDataTable(list);
    }

    /**
     * 导出商品模版列表
     */
    @PreAuthorize("@ss.hasPermi('traces:temple:export')")
    @Log(title = "商品模版", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusProductTemple cusProductTemple)
    {
        List<CusProductTemple> list = cusProductTempleService.selectCusProductTempleList(cusProductTemple);
        ExcelUtil<CusProductTemple> util = new ExcelUtil<CusProductTemple>(CusProductTemple.class);
        return util.exportExcel(list, "temple");
    }

    /**
     * 获取商品模版详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:temple:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return AjaxResult.success(cusProductTempleService.selectCusProductTempleById(id));
    }

    /**
     * 新增商品模版
     */
    @Log(title = "商品模版", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusProductTemple cusProductTemple)
    {
        return toAjax(cusProductTempleService.insertCusProductTemple(cusProductTemple));
    }

    /**
     * 修改商品模版
     */
    @PreAuthorize("@ss.hasPermi('traces:temple:edit')")
    @Log(title = "商品模版", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusProductTemple cusProductTemple)
    {
        return toAjax(cusProductTempleService.updateCusProductTemple(cusProductTemple));
    }

    /**
     * 删除商品模版
     */
    @PreAuthorize("@ss.hasPermi('traces:temple:remove')")
    @Log(title = "商品模版", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(cusProductTempleService.deleteCusProductTempleByIds(ids));
    }


    /**
     * 根据商品ID查询模板信息
     */
        @GetMapping("/detail/{productId}")
    public AjaxResult getTempleDetailByProductId(@PathVariable("productId") String productId)
    {
        return AjaxResult.success(cusProductTempleService.selectTempleDetailByProductId(productId));
    }

    /**
     * 根据当前部门名称查询商品模版列表
     */
    @GetMapping("/listByDept")
    public TableDataInfo listByDept()
    {
        startPage();
        List<CusProductTemple> list = cusProductTempleService.selectCusProductTempleListByDept();
        return getDataTable(list);
    }
}
