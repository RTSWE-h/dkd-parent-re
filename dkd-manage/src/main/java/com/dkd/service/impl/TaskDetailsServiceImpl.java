// 文件路径: src/main/java/com/dkd/service/impl/TaskDetailsServiceImpl.java
package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.TaskDetails;
import com.dkd.mapper.TaskDetailsMapper;
import com.dkd.service.TaskDetailsService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Admin
 * @description 针对表【tb_task_details(工单详情表)】的数据库操作Service实现
 */
@Service
public class TaskDetailsServiceImpl extends ServiceImpl<TaskDetailsMapper, TaskDetails> implements TaskDetailsService {

    @Override
    public List<TaskDetails> selectTaskDetailsList(TaskDetails taskDetails) {
        return getBaseMapper().selectTaskDetailsList(taskDetails);
    }

    @Override
    public TaskDetails selectTaskDetailsById(Long detailsId) {
        return getBaseMapper().selectTaskDetailsById(detailsId);
    }

    @Override
    public int insertTaskDetails(TaskDetails taskDetails) {
        return getBaseMapper().insertTaskDetails(taskDetails);
    }

    @Override
    public int updateTaskDetails(TaskDetails taskDetails) {
        return getBaseMapper().updateTaskDetails(taskDetails);
    }

    @Override
    public int deleteTaskDetailsByIds(Long[] detailsIds) {
        return getBaseMapper().deleteTaskDetailsByIds(detailsIds);
    }

    @Override
    public int insertTaskDetailsBatch(List<TaskDetails> details) {
        return getBaseMapper().insertTaskDetailsBatch(details);
    }
}
