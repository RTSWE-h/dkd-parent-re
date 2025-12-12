package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.TaskDetails;
import com.dkd.service.TaskDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("manage/taskDetails")
public class TaskDetailsController extends BaseController {
    @Autowired
    private TaskDetailsService taskDetailsService;

    /**
     * 获取工单详情列表
     * @param taskDetails 查询条件
     * @return 工单详情列表数据
     */
    @PreAuthorize("@ss.hasPermi('manage:taskDetails:list')")
    @GetMapping("/list")
    public TableDataInfo list(TaskDetails taskDetails){
        startPage();
        List<TaskDetails> list = taskDetailsService.selectTaskDetailsList(taskDetails);
        return getDataTable(list);
    }

    /**
     * 获取工单详情项详情
     * @param detailsId 工单详情项ID
     * @return 工单详情项详情
     */
    @PreAuthorize("@ss.hasPermi('manage:taskDetails:list')")
    @GetMapping("/{detailsId}")
    public AjaxResult getInfo(@PathVariable Long detailsId){
        return success(taskDetailsService.selectTaskDetailsById(detailsId));
    }

    /**
     * 新增工单详情项
     * @param taskDetails 工单详情项信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:taskDetails:add')")
    @PostMapping
    public AjaxResult add(@RequestBody TaskDetails taskDetails){
        return toAjax(taskDetailsService.insertTaskDetails(taskDetails));
    }

    /**
     * 修改工单详情项
     * @param taskDetails 工单详情项信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:taskDetails:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody TaskDetails taskDetails){
        return toAjax(taskDetailsService.updateTaskDetails(taskDetails));
    }

    /**
     * 删除工单详情项
     * @param detailsIds 工单详情项ID数组
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:taskDetails:remove')")
    @DeleteMapping("/{detailsIds}")
    public AjaxResult remove(@PathVariable Long[] detailsIds){
        return toAjax(taskDetailsService.deleteTaskDetailsByIds(detailsIds));
    }

    @PreAuthorize("@ss.hasPermi('manage:taskDetails:list')")
    @GetMapping("/byTaskId/{taskId}")
    public AjaxResult getByTaskId(@PathVariable("taskId") Long taskId){
        TaskDetails taskDetails = new TaskDetails();
        taskDetails.setTaskId(taskId);
        return success(taskDetailsService.selectTaskDetailsList(taskDetails));
    }
}
