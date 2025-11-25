package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.VmType;
import com.dkd.service.VmTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manage/vmType")
public class VmTypeController extends BaseController {

    @Autowired
    private VmTypeService vmTypeService;

    /**
     * 查询VmType列表
     */
    @PreAuthorize("@ss.hasPermi('manage:vmType:list')")
    @GetMapping("/list")
    public TableDataInfo list(VmType vmType) {
        startPage();
        List<VmType> list = vmTypeService.selectVmTypeList(vmType);
        return getDataTable(list);
    }

    /**
     * 根据ID获取VmType详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:vmType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id) {
        return AjaxResult.success(vmTypeService.selectVmTypeById(id));
    }

    /**
     * 新增VmType
     */
    @PreAuthorize("@ss.hasPermi('manage:vmType:add')")
    @PostMapping
    public AjaxResult add(@RequestBody VmType vmType) {
        return toAjax(vmTypeService.insertVmType(vmType));
    }

    /**
     * 修改VmType
     */
    @PreAuthorize("@ss.hasPermi('manage:vmType:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody VmType vmType) {
        return toAjax(vmTypeService.updateVmType(vmType));
    }

    /**
     * 删除VmType
     */
    @PreAuthorize("@ss.hasPermi('manage:vmType:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids) {
        return toAjax(vmTypeService.deleteVmTypeByIds(ids));
    }
}
