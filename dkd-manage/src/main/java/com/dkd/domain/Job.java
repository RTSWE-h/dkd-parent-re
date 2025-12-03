package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * 自动补货任务
 * @TableName tb_job
 */
@TableName(value ="tb_job")
@Data
public class Job extends BaseEntity {
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 警戒值百分比
     */
    @TableField(value = "alert_value")
    private Integer alertValue;
}
