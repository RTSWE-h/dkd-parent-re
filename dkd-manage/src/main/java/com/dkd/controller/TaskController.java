package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.Task;
import com.dkd.domain.dto.TaskDto;
import com.dkd.domain.vo.TaskVo;
import com.dkd.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("manage/task")
public class TaskController extends BaseController {
    @Autowired
    private TaskService taskService;

    /**
     * 获取工单列表
     * @param task 查询条件
     * @return 工单列表数据
     */
    @PreAuthorize("@ss.hasPermi('manage:task:list')")
    @GetMapping("/list")
    public TableDataInfo list(Task task){
        startPage();
        List<TaskVo> voList = taskService.selectTaskVoList(task);
        return getDataTable(voList);
    }

    /**
     * 获取工单详情
     * @param taskId 工单ID
     * @return 工单详情
     */
    @PreAuthorize("@ss.hasPermi('manage:task:query')")
    @GetMapping("/{taskId}")
    public AjaxResult getInfo(@PathVariable Long taskId){
        return success(taskService.selectTaskById(taskId));
    }

    /**
     * 新增工单
     * @param taskDto 工单信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:task:add')")
    @PostMapping
    public AjaxResult add(@RequestBody TaskDto taskDto){
        return toAjax(taskService.insertTask(taskDto));
    }

    /**
     * 修改工单
     * @param task 工单信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:task:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody Task task){
        return toAjax(taskService.updateTask(task));
    }

    /**
     * 删除工单
     * @param taskIds 工单ID数组
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:task:remove')")
    @DeleteMapping("/{taskIds}")
    public AjaxResult remove(@PathVariable Long[] taskIds){
        return toAjax(taskService.deleteTaskByIds(taskIds));
    }

    @PutMapping("/cancel")
    public AjaxResult cancel(@RequestBody Task task){
        return toAjax(taskService.cancelTask(task));
    }


}
