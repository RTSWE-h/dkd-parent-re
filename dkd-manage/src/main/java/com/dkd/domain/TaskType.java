package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * 工单类型
 * @TableName tb_task_type
 */
@TableName(value ="tb_task_type")
@Data
public class TaskType extends BaseEntity {
    /**
     * 类型ID
     */
    @TableId(value = "type_id", type = IdType.AUTO)
    private Integer typeId;

    /**
     * 类型名称
     */
    @TableField(value = "type_name")
    private String typeName;

    /**
     * 工单类型。1:维修工单;2:运营工单
     */
    @TableField(value = "type")
    private Integer type;
}
