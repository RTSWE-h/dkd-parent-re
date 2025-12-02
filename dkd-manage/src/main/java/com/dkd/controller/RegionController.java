package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.Region;
import com.dkd.domain.vo.RegionVo;
import com.dkd.service.RegionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("manage/region")
public class RegionController extends BaseController {
    @Autowired
    RegionService regionService;

    /**
     * 获取区域列表
     * @param region 查询条件
     * @return 区域列表数据
     */
    @PreAuthorize("@ss.hasPermi('manage:region:list')")
    @GetMapping("/list")
    public TableDataInfo list(Region region){
        startPage();
        List<RegionVo> voList = regionService.selectRegionVoList(region);
        return getDataTable(voList);
    }

    /**
     * 获取区域详情
     * @param id 区域ID
     * @return 区域详情
     */
    @PreAuthorize("@ss.hasPermi('manage:node:list')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Integer id){
        return success(regionService.selectRegionById(id));
    }

    /**
     * 新增区域
     * @param region 区域信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:region:add')")
    @PostMapping
    public AjaxResult add(@RequestBody Region region){
        return toAjax(regionService.insertRegion(region));
    }

    /**
     * 修改区域
     * @param region 区域信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:region:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody Region region){
        return toAjax(regionService.updateRegion(region));
    }

    /**
     * 删除区域
     * @param ids 区域ID
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:region:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids){
        return toAjax(regionService.deleteRegionByIds(ids));
    }
}
