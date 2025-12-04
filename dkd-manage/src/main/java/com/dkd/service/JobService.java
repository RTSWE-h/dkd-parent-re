// 文件路径: src/main/java/com/dkd/service/JobService.java
package com.dkd.service;

import com.dkd.domain.Job;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author Admin
 * @description 针对表【tb_job(任务表)】的数据库操作Service
 */
public interface JobService extends IService<Job> {

    /**
     * 查询任务列表
     * @param job 查询条件
     * @return 任务列表
     */
    List<Job> selectJobList(Job job);

    /**
     * 根据ID查询任务
     * @param id 任务ID
     * @return 任务信息
     */
    Job selectJobById(Integer id);

    /**
     * 新增任务
     * @param job 任务信息
     * @return 影响行数
     */
    int insertJob(Job job);

    /**
     * 修改任务
     * @param job 任务信息
     * @return 影响行数
     */
    int updateJob(Job job);

    /**
     * 根据ID删除任务
     * @param ids 任务ID数组
     * @return 影响行数
     */
    int deleteJobByIds(Integer[] ids);
}
