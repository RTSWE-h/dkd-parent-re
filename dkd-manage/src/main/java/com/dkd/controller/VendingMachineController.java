package com.dkd.controller;

import com.dkd.domain.VendingMachine;
import com.dkd.service.VendingMachineService;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.common.core.controller.BaseController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 售货机设备Controller
 *
 * @author dkd
 * @date 2023-xx-xx
 */
@RestController
@RequestMapping("/manage/vm")
public class VendingMachineController extends BaseController {

    @Autowired
    private VendingMachineService vendingMachineService;

    /**
     * 查询售货机设备列表
     */
    @PreAuthorize("@ss.hasPermi('manage:vm:list')")
    @GetMapping("/list")
    public TableDataInfo list(VendingMachine vendingMachine) {
        startPage();
        List<VendingMachine> list = vendingMachineService.selectVendingMachineList(vendingMachine);
        return getDataTable(list);
    }

    /**
     * 获取售货机设备详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:vm:list')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return AjaxResult.success(vendingMachineService.selectVendingMachineById(id));
    }

    /**
     * 新增售货机设备
     */
    @PreAuthorize("@ss.hasPermi('manage:vm:add')")
    @PostMapping
    public AjaxResult add(@RequestBody VendingMachine vendingMachine) {
        return toAjax(vendingMachineService.insertVendingMachine(vendingMachine));
    }

    /**
     * 修改售货机设备
     */
    @PreAuthorize("@ss.hasPermi('manage:vm:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody VendingMachine vendingMachine) {
        return toAjax(vendingMachineService.updateVendingMachine(vendingMachine));
    }

    /**
     * 删除售货机设备
     */
    @PreAuthorize("@ss.hasPermi('manage:vm:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(vendingMachineService.deleteVendingMachineByIds(ids));
    }
}
