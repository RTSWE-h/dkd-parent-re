package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.Task;
import com.dkd.service.TaskService;
import com.dkd.mapper.TaskMapper;
import org.springframework.stereotype.Service;

/**
* @author Admin
* @description 针对表【tb_task(工单表)】的数据库操作Service实现
* @createDate 2025-12-03 11:40:57
*/
@Service
public class TaskServiceImpl extends ServiceImpl<TaskMapper, Task>
    implements TaskService{

}




