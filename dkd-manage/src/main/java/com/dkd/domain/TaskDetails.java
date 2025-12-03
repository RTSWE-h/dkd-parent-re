package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * 工单详情，只有补货工单才有
 * @TableName tb_task_details
 */
@TableName(value ="tb_task_details")
@Data
public class TaskDetails extends BaseEntity {
    /**
     * 详情ID
     */
    @TableId(value = "details_id", type = IdType.AUTO)
    private Long detailsId;

    /**
     * 工单Id
     */
    @TableField(value = "task_id")
    private Long taskId;

    /**
     * 货道编号
     */
    @TableField(value = "channel_code")
    private String channelCode;

    /**
     * 补货期望容量
     */
    @TableField(value = "expect_capacity")
    private Integer expectCapacity;

    /**
     * 商品Id
     */
    @TableField(value = "sku_id")
    private Long skuId;

    /**
     * 商品名称
     */
    @TableField(value = "sku_name")
    private String skuName;

    /**
     * 商品图片
     */
    @TableField(value = "sku_image")
    private String skuImage;
}
