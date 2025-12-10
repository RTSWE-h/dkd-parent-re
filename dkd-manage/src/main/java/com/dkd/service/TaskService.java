// 文件路径: src/main/java/com/dkd/service/TaskService.java
package com.dkd.service;

import com.dkd.domain.Task;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dkd.domain.dto.TaskDto;
import com.dkd.domain.vo.TaskVo;

import java.util.List;

/**
 * @author Admin
 * @description 针对表【tb_task(工单表)】的数据库操作Service
 */
public interface TaskService extends IService<Task> {

    /**
     * 查询工单列表
     * @param task 查询条件
     * @return 工单列表
     */
    List<TaskVo> selectTaskVoList(Task task);

    /**
     * 根据ID查询工单
     * @param taskId 工单ID
     * @return 工单信息
     */
    Task selectTaskById(Long taskId);

    /**
     * 新增工单
     * @param taskDto 工单信息
     * @return 影响行数
     */
    int insertTask(TaskDto taskDto);

    /**
     * 修改工单
     * @param task 工单信息
     * @return 影响行数
     */
    int updateTask(Task task);

    /**
     * 根据ID删除工单
     * @param taskIds 工单ID数组
     * @return 影响行数
     */
    int deleteTaskByIds(Long[] taskIds);

    int cancelTask(Task task);
}
