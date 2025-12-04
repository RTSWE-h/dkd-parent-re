// 文件路径: src/main/java/com/dkd/service/TaskTypeService.java
package com.dkd.service;

import com.dkd.domain.TaskType;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author Admin
 * @description 针对表【tb_task_type(工单类型表)】的数据库操作Service
 */
public interface TaskTypeService extends IService<TaskType> {

    /**
     * 查询工单类型列表
     * @param taskType 查询条件
     * @return 工单类型列表
     */
    List<TaskType> selectTaskTypeList(TaskType taskType);

    /**
     * 根据ID查询工单类型
     * @param typeId 工单类型ID
     * @return 工单类型信息
     */
    TaskType selectTaskTypeById(Integer typeId);

    /**
     * 新增工单类型
     * @param taskType 工单类型信息
     * @return 影响行数
     */
    int insertTaskType(TaskType taskType);

    /**
     * 修改工单类型
     * @param taskType 工单类型信息
     * @return 影响行数
     */
    int updateTaskType(TaskType taskType);

    /**
     * 根据ID删除工单类型
     * @param typeIds 工单类型ID数组
     * @return 影响行数
     */
    int deleteTaskTypeByIds(Integer[] typeIds);
}
