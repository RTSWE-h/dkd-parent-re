// 文件路径: src/main/java/com/dkd/service/impl/TaskTypeServiceImpl.java
package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.TaskType;
import com.dkd.mapper.TaskTypeMapper;
import com.dkd.service.TaskTypeService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Admin
 * @description 针对表【tb_task_type(工单类型表)】的数据库操作Service实现
 */
@Service
public class TaskTypeServiceImpl extends ServiceImpl<TaskTypeMapper, TaskType> implements TaskTypeService {

    @Override
    public List<TaskType> selectTaskTypeList(TaskType taskType) {
        return getBaseMapper().selectTaskTypeList(taskType);
    }

    @Override
    public TaskType selectTaskTypeById(Integer typeId) {
        return getBaseMapper().selectTaskTypeById(typeId);
    }

    @Override
    public int insertTaskType(TaskType taskType) {
        return getBaseMapper().insertTaskType(taskType);
    }

    @Override
    public int updateTaskType(TaskType taskType) {
        return getBaseMapper().updateTaskType(taskType);
    }

    @Override
    public int deleteTaskTypeByIds(Integer[] typeIds) {
        return getBaseMapper().deleteTaskTypeByIds(typeIds);
    }
}
