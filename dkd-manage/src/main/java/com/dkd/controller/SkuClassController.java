package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.SkuClass;
import com.dkd.service.SkuClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品类型控制器
 */
@RestController
@RequestMapping("/manage/skuClass")
public class SkuClassController extends BaseController {

    @Autowired
    private SkuClassService skuClassService;

    /**
     * 查询商品类型列表
     */
    @PreAuthorize("@ss.hasPermi('manage:skuClass:list')")
    @GetMapping("/list")
    public TableDataInfo list(SkuClass skuClass) {
        startPage();
        List<SkuClass> list = skuClassService.selectSkuClassList(skuClass);
        return getDataTable(list);
    }

    /**
     * 根据id查看详情
     */
    @PreAuthorize("@ss.hasPermi('manage:skuClass:query')")
    @GetMapping(value = "/{classId}")
    public AjaxResult getInfo(@PathVariable Integer classId) {
        return success(skuClassService.selectSkuClassById(classId));
    }

    /**
     * 新增商品类型
     */
    @PreAuthorize("@ss.hasPermi('manage:skuClass:add')")
    @PostMapping
    public AjaxResult add(@RequestBody SkuClass skuClass) {
        skuClass.setCreateBy(getUsername());
        return toAjax(skuClassService.insertSkuClass(skuClass));
    }

    /**
     * 修改商品类型
     */
    @PreAuthorize("@ss.hasPermi('manage:skuClass:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody SkuClass skuClass) {
        skuClass.setUpdateBy(getUsername());
        return toAjax(skuClassService.updateSkuClass(skuClass));
    }

    /**
     * 删除商品类型
     */
    @PreAuthorize("@ss.hasPermi('manage:skuClass:remove')")
    @DeleteMapping("/{classIds}")
    public AjaxResult remove(@PathVariable Integer[] classIds) {
        return toAjax(skuClassService.deleteSkuClassByIds(classIds));
    }
}
