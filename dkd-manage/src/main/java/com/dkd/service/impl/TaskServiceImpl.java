// 文件路径: src/main/java/com/dkd/service/impl/TaskServiceImpl.java
package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.Task;
import com.dkd.domain.vo.TaskVo;
import com.dkd.mapper.TaskMapper;
import com.dkd.service.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Admin
 * @description 针对表【tb_task(工单表)】的数据库操作Service实现
 */
@Service
public class TaskServiceImpl extends ServiceImpl<TaskMapper, Task> implements TaskService {

    @Override
    public List<TaskVo> selectTaskVoList(Task task) {
        return getBaseMapper().selectTaskVoList(task);
    }

    @Override
    public Task selectTaskById(Long taskId) {
        return getBaseMapper().selectTaskById(taskId);
    }

    @Override
    public int insertTask(Task task) {
        return getBaseMapper().insertTask(task);
    }

    @Override
    public int updateTask(Task task) {
        return getBaseMapper().updateTask(task);
    }

    @Override
    public int deleteTaskByIds(Long[] taskIds) {
        return getBaseMapper().deleteTaskByIds(taskIds);
    }

    @Override
    public int cancelTask(Task task) {
        return getBaseMapper().cancelTask(task);
    }
}
