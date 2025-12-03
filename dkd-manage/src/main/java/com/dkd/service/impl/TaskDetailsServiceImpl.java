package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.TaskDetails;
import com.dkd.service.TaskDetailsService;
import com.dkd.mapper.TaskDetailsMapper;
import org.springframework.stereotype.Service;

/**
* @author Admin
* @description 针对表【tb_task_details(工单详情，只有补货工单才有)】的数据库操作Service实现
* @createDate 2025-12-03 11:41:03
*/
@Service
public class TaskDetailsServiceImpl extends ServiceImpl<TaskDetailsMapper, TaskDetails>
    implements TaskDetailsService{

}




