// 文件路径: src/main/java/com/dkd/service/TaskDetailsService.java
package com.dkd.service;

import com.dkd.domain.TaskDetails;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author Admin
 * @description 针对表【tb_task_details(工单详情表)】的数据库操作Service
 */
public interface TaskDetailsService extends IService<TaskDetails> {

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
     * 修改工单详情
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

    /**
     * 批量插入工单详情
     * @param taskDetailsList
     * @return
     */
    int insertTaskDetailsBatch(List<TaskDetails> taskDetailsList);
}
