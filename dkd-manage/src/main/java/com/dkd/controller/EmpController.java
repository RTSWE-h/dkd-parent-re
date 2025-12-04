package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.Emp;
import com.dkd.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("manage/emp")
public class EmpController extends BaseController {

    @Autowired
    private EmpService empService;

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

    @GetMapping("/operationList/{innerCode}")
    public AjaxResult operationList(@PathVariable String innerCode) {
        return success(empService.operationList(innerCode));
    }
}
