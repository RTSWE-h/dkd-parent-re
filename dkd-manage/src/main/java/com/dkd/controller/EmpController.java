package com.dkd.controller;

import com.dkd.common.constant.DkdContants;
import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.Emp;
import com.dkd.domain.VendingMachine;
import com.dkd.service.EmpService;
import com.dkd.service.VendingMachineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("manage/emp")
public class EmpController extends BaseController {

    @Autowired
    private EmpService empService;

    @Autowired
    private VendingMachineService vendingMachineService;

    /**
     * 查询员工列表
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:list')")
    @GetMapping("/list")
    public TableDataInfo list(Emp emp) {
        startPage();
        List<Emp> list = empService.selectEmpList(emp);
        return getDataTable(list);
    }

    /**
     * 获取员工详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id) {
        return AjaxResult.success(empService.selectEmpById(id));
    }

    /**
     * 新增员工
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:add')")
    @PostMapping
    public AjaxResult add(@RequestBody Emp emp) {
        return toAjax(empService.insertEmp(emp));
    }

    /**
     * 修改员工
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody Emp emp) {
        return toAjax(empService.updateEmp(emp));
    }

    /**
     * 批量删除员工
     */
    @PreAuthorize("@ss.hasPermi('manage:emp:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids) {
        return toAjax(empService.deleteEmpByIds(ids));
    }

    @PreAuthorize("@ss.hasPermi('manage:emp:list')")
    @GetMapping("/operationList/{innerCode}")
    public AjaxResult operationList(@PathVariable String innerCode) {
        VendingMachine vendingMachine = vendingMachineService.selectVendingMachineByInnerCode(innerCode);

        if (vendingMachine == null) {
            return error("设备不存在");
        }

        Emp emp = new Emp();
        emp.setRegionId(vendingMachine.getRegionId());
        emp.setRoleCode(DkdContants.ROLE_CODE_BUSINESS);
        emp.setStatus(DkdContants.EMP_STATUS_NORMAL);
        return success(empService.selectEmpList(emp));
    }

    @PreAuthorize("@ss.hasPermi('manage:emp:list')")
    @GetMapping("/businessList/{innerCode}")
    public AjaxResult businessList(@PathVariable String innerCode) {
        VendingMachine vendingMachine = vendingMachineService.selectVendingMachineByInnerCode(innerCode);

        if (vendingMachine == null) {
            return error("设备不存在");
        }

        Emp emp = new Emp();
        emp.setRegionId(vendingMachine.getRegionId()); //通过区域id查询这个区域的负责人
        emp.setRoleCode(DkdContants.ROLE_CODE_BUSINESS);
        emp.setStatus(DkdContants.EMP_STATUS_NORMAL);
        return success(empService.selectEmpList(emp));
    }
}
