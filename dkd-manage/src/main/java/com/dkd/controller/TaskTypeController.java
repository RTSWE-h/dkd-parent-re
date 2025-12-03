package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.TaskType;
import com.dkd.service.TaskTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("manage/task/type")
public class TaskTypeController extends BaseController {
    @Autowired
    private TaskTypeService taskTypeService;

    /**
     * 获取工单类型列表
     * @param taskType 查询条件
     * @return 工单类型列表数据
     */
    @PreAuthorize("@ss.hasPermi('manage:task:type:list')")
    @GetMapping("/list")
    public TableDataInfo list(TaskType taskType){
        startPage();
        List<TaskType> list = taskTypeService.selectTaskTypeList(taskType);
        return getDataTable(list);
    }

    /**
     * 获取工单类型详情
     * @param typeId 工单类型ID
     * @return 工单类型详情
     */
    @PreAuthorize("@ss.hasPermi('manage:task:type:query')")
    @GetMapping("/{typeId}")
    public AjaxResult getInfo(@PathVariable Integer typeId){
        return success(taskTypeService.selectTaskTypeById(typeId));
    }

    /**
     * 新增工单类型
     * @param taskType 工单类型信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:task:type:add')")
    @PostMapping
    public AjaxResult add(@RequestBody TaskType taskType){
        return toAjax(taskTypeService.insertTaskType(taskType));
    }

    /**
     * 修改工单类型
     * @param taskType 工单类型信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:task:type:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody TaskType taskType){
        return toAjax(taskTypeService.updateTaskType(taskType));
    }

    /**
     * 删除工单类型
     * @param typeIds 工单类型ID数组
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:task:type:remove')")
    @DeleteMapping("/{typeIds}")
    public AjaxResult remove(@PathVariable Integer[] typeIds){
        return toAjax(taskTypeService.deleteTaskTypeByIds(typeIds));
    }
}
