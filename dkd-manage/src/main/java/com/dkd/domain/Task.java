package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import java.util.Date;
import lombok.Data;

/**
 * 工单表
 * @TableName tb_task
 */
@TableName(value ="tb_task")
@Data
public class Task extends BaseEntity {
    /**
     * 工单ID
     */
    @TableId(value = "task_id", type = IdType.AUTO)
    private Long taskId;

    /**
     * 工单编号
     */
    @TableField(value = "task_code")
    private String taskCode;

    /**
     * 工单状态
     */
    @TableField(value = "task_status")
    private Integer taskStatus;

    /**
     * 创建类型 0：自动 1：手动
     */
    @TableField(value = "create_type")
    private Integer createType;

    /**
     * 售货机编码
     */
    @TableField(value = "inner_code")
    private String innerCode;

    /**
     * 执行人id
     */
    @TableField(value = "user_id")
    private Integer userId;

    /**
     * 执行人名称
     */
    @TableField(value = "user_name")
    private String userName;

    /**
     * 所属区域Id
     */
    @TableField(value = "region_id")
    private Long regionId;

    /**
     * 备注
     */
    @TableField(value = "desc")
    private String desc;

    /**
     * 工单类型id
     */
    @TableField(value = "product_type_id")
    private Integer productTypeId;

    /**
     * 指派人Id
     */
    @TableField(value = "assignor_id")
    private Integer assignorId;

    /**
     * 地址
     */
    @TableField(value = "addr")
    private String addr;
}
