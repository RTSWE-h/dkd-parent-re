// 文件路径: src/main/java/com/dkd/mapper/TaskDetailsMapper.java
package com.dkd.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dkd.domain.TaskDetails;

import java.util.List;

/**
 * @author Admin
 * @description 针对表【tb_task_details(工单详情表)】的数据库操作Mapper
 */
public interface TaskDetailsMapper extends BaseMapper<TaskDetails> {

    /**
     * 查询工单详情列表
     * @param taskDetails 查询条件
     * @return 工单详情列表
     */
    List<TaskDetails> selectTaskDetailsList(TaskDetails taskDetails);

    /**
     * 根据ID查询工单详情
     * @param detailsId 工单详情ID
     * @return 工单详情信息
     */
    TaskDetails selectTaskDetailsById(Long detailsId);

    /**
     * 新增工单详情
     * @param taskDetails 工单详情信息
     * @return 影响行数
     */
    int insertTaskDetails(TaskDetails taskDetails);

    /**
     * 更新工单详情
     * @param taskDetails 工单详情信息
     * @return 影响行数
     */
    int updateTaskDetails(TaskDetails taskDetails);

    /**
     * 根据ID删除工单详情
     * @param detailsIds 工单详情ID数组
     * @return 影响行数
     */
    int deleteTaskDetailsByIds(Long[] detailsIds);

    int insertTaskDetailsBatch(List<TaskDetails> details);
}
