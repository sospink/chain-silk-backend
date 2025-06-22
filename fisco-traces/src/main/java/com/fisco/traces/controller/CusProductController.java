package com.fisco.traces.controller;

import java.util.List;

import com.fisco.traces.domain.vo.ProductTempleVo;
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
import com.fisco.traces.domain.CusProduct;
import com.fisco.traces.service.ICusProductService;
import com.fisco.common.utils.poi.ExcelUtil;
import com.fisco.common.core.page.TableDataInfo;

/**
 * 商品信息Controller
 * 
 * @author fisco
 * @date 2025-06-08
 */
@RestController
@RequestMapping("/traces/goods")
public class CusProductController extends BaseController
{
    @Autowired
    private ICusProductService cusProductService;

    /**
     * 查询商品信息列表
     */
    @GetMapping("/list")
    public TableDataInfo list(CusProduct cusProduct)
    {
        startPage();
        List<CusProduct> list = cusProductService.selectCusProductList(cusProduct);
        return getDataTable(list);
    }

    /**
     * 导出商品信息列表
     */
    @PreAuthorize("@ss.hasPermi('traces:goods:export')")
    @Log(title = "商品信息", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(CusProduct cusProduct)
    {
        List<CusProduct> list = cusProductService.selectCusProductList(cusProduct);
        ExcelUtil<CusProduct> util = new ExcelUtil<CusProduct>(CusProduct.class);
        return util.exportExcel(list, "goods");
    }

    /**
     * 获取商品信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('traces:goods:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(cusProductService.selectCusProductById(id));
    }

    /**
     * 新增商品信息
     */
    @PreAuthorize("@ss.hasPermi('traces:goods:add')")
    @Log(title = "商品信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CusProduct cusProduct)
    {
        return toAjax(cusProductService.insertCusProduct(cusProduct));
    }

    /**
     * 修改商品信息
     */
    @PreAuthorize("@ss.hasPermi('traces:goods:edit')")
    @Log(title = "商品信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CusProduct cusProduct)
    {
        return toAjax(cusProductService.updateCusProduct(cusProduct));
    }

    /**
     * 删除商品信息
     */
    @PreAuthorize("@ss.hasPermi('traces:goods:remove')")
    @Log(title = "商品信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(cusProductService.deleteCusProductByIds(ids));
    }


    /**
     * 根据当前部门信息获取商品列表
     */
    @GetMapping("/listByDept")
    public TableDataInfo listByDept()
    {
        startPage();
        List<CusProduct> list = cusProductService.selectCusProductListByDeptName();
        return getDataTable(list);
    }


    /**
     * 获取快速定制的商品信息和模板信息
     */

    @GetMapping("/listByTemple")
    public TableDataInfo listByTemple()
    {
        startPage();
        List<ProductTempleVo> list = cusProductService.selectCusProductListByTemple();
        return getDataTable(list);
    }
}
