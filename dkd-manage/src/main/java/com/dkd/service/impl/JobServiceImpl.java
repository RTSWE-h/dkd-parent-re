package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.Job;
import com.dkd.service.JobService;
import com.dkd.mapper.JobMapper;
import org.springframework.stereotype.Service;

/**
* @author Admin
* @description 针对表【tb_job(自动补货任务)】的数据库操作Service实现
* @createDate 2025-12-03 11:41:11
*/
@Service
public class JobServiceImpl extends ServiceImpl<JobMapper, Job>
    implements JobService{

}




