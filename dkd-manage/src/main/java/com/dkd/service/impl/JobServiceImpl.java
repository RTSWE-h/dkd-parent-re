// 文件路径: src/main/java/com/dkd/service/impl/JobServiceImpl.java
package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.Job;
import com.dkd.mapper.JobMapper;
import com.dkd.service.JobService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Admin
 * @description 针对表【tb_job(任务表)】的数据库操作Service实现
 */
@Service
public class JobServiceImpl extends ServiceImpl<JobMapper, Job> implements JobService {

    /**
     * 获取任务列表
     * @param job 查询条件
     * @return
     */
    @Override
    public List<Job> selectJobList(Job job) {
        return getBaseMapper().selectJobList(job);
    }

    /**
     * 获取任务详情
     * @param id 任务ID
     * @return
     */
    @Override
    public Job selectJobById(Integer id) {
        return getBaseMapper().selectJobById(id);
    }

    /**
     * 新增任务
     * @param job 任务信息
     * @return
     */
    @Override
    public int insertJob(Job job) {
        return getBaseMapper().insertJob(job);
    }

    /**
     * 修改任务
     * @param job 任务信息
     * @return
     */
    @Override
    public int updateJob(Job job) {
        return getBaseMapper().updateJob(job);
    }

    /**
     * 删除任务
     * @param ids 任务ID
     * @return
     */
    @Override
    public int deleteJobByIds(Integer[] ids) {
        return getBaseMapper().deleteJobByIds(ids);
    }
}
