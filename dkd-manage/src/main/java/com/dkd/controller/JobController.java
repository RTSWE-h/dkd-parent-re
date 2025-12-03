package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.Job;
import com.dkd.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("manage/job")
public class JobController extends BaseController {
    @Autowired
    private JobService jobService;

    /**
     * 获取自动补货任务列表
     * @param job 查询条件
     * @return 自动补货任务列表数据
     */
    @PreAuthorize("@ss.hasPermi('manage:job:list')")
    @GetMapping("/list")
    public TableDataInfo list(Job job){
        startPage();
        List<Job> list = jobService.selectJobList(job);
        return getDataTable(list);
    }

    /**
     * 获取自动补货任务详情
     * @param id 任务ID
     * @return 任务详情
     */
    @PreAuthorize("@ss.hasPermi('manage:job:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Integer id){
        return success(jobService.selectJobById(id));
    }

    /**
     * 新增自动补货任务
     * @param job 任务信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:job:add')")
    @PostMapping
    public AjaxResult add(@RequestBody Job job){
        return toAjax(jobService.insertJob(job));
    }

    /**
     * 修改自动补货任务
     * @param job 任务信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:job:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody Job job){
        return toAjax(jobService.updateJob(job));
    }

    /**
     * 删除自动补货任务
     * @param ids 任务ID数组
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:job:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids){
        return toAjax(jobService.deleteJobByIds(ids));
    }
}
