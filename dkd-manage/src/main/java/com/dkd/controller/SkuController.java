package com.dkd.controller;

import com.dkd.common.annotation.Log;
import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.common.enums.BusinessType;
import com.dkd.common.utils.poi.ExcelUtil;
import com.dkd.domain.Sku;
import com.dkd.service.SkuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 商品控制器
 */
@RestController
@RequestMapping("/manage/sku")
public class SkuController extends BaseController {

    @Autowired
    private SkuService skuService;

    /**
     * 查询商品列表
     */
    @PreAuthorize("@ss.hasPermi('manage:sku:list')")
    @GetMapping("/list")
    public TableDataInfo list(Sku sku) {
        startPage();
        List<Sku> list = skuService.selectSkuList(sku);
        return getDataTable(list);
    }

    /**
     * 导出商品管理列表
     */
    @PreAuthorize("@ss.hasPermi('manage:sku:export')")
    @Log(title = "商品管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Sku sku)
    {
        List<Sku> list = skuService.selectSkuList(sku);
        ExcelUtil<Sku> util = new ExcelUtil<Sku>(Sku.class);
        util.exportExcel(response, list, "商品管理数据");
    }

    /**
     * 导入商品管理列表
     */
    @PreAuthorize("@ss.hasPermi('manage:sku:add')")
    @Log(title = "商品管理", businessType = BusinessType.IMPORT)
    @PostMapping("/import")
    public AjaxResult excelImport(MultipartFile file) throws Exception{
        ExcelUtil<Sku> util = new ExcelUtil<Sku>(Sku.class);
        List<Sku> skuList= util.importExcel(file.getInputStream());
        // 批量新增
        return toAjax(skuService.insertSkuBatch(skuList));
    }

    /**
     * 根据id查看详情
     */
    @PreAuthorize("@ss.hasPermi('manage:sku:query')")
    @GetMapping(value = "/{skuId}")
    public AjaxResult getInfo(@PathVariable Long skuId) {
        return success(skuService.selectSkuById(skuId));
    }

    /**
     * 新增商品
     */
    @PreAuthorize("@ss.hasPermi('manage:sku:add')")
    @PostMapping
    public AjaxResult add(@RequestBody Sku sku) {
        sku.setCreateBy(getUsername());
        return toAjax(skuService.insertSku(sku));
    }

    /**
     * 修改商品
     */
    @PreAuthorize("@ss.hasPermi('manage:sku:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody Sku sku) {
        sku.setUpdateBy(getUsername());
        return toAjax(skuService.updateSku(sku));
    }

    /**
     * 删除商品
     */
    @PreAuthorize("@ss.hasPermi('manage:sku:remove')")
    @DeleteMapping("/{skuIds}")
    public AjaxResult remove(@PathVariable Long[] skuIds) {
        return toAjax(skuService.deleteSkuByIds(skuIds));
    }

    /*@PreAuthorize("@ss.hasPermi('manage:sku:add')")
    @Log(title = "商品管理", businessType = BusinessType.IMPORT)
    @PostMapping("/import")
    public AjaxResult importData(MultipartFile file) throws IOException {
        ExcelUtil<Sku > util = new ExcelUtil<Sku>(Sku.class);
        List<Sku> list = util.importExcel(file.getInputStream());
        return toAjax(skuService.insertSkuBatch(list));
    }*/


}
