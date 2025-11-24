package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import java.util.Date;
import lombok.Data;

/**
 * 售货机货道表
 * @TableName tb_channel
 */
@TableName(value ="tb_channel")
@Data
public class Channel extends BaseEntity {
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 货道编号
     */
    @TableField(value = "channel_code")
    private String channelCode;

    /**
     * 商品Id
     */
    @TableField(value = "sku_id")
    private Long skuId;

    /**
     * 售货机Id
     */
    @TableField(value = "vm_id")
    private Long vmId;

    /**
     * 售货机软编号
     */
    @TableField(value = "inner_code")
    private String innerCode;

    /**
     * 货道最大容量
     */
    @TableField(value = "max_capacity")
    private Integer maxCapacity;

    /**
     * 货道当前容量
     */
    @TableField(value = "current_capacity")
    private Integer currentCapacity;

    /**
     * 上次补货时间
     */
    @TableField(value = "last_supply_time")
    private Date lastSupplyTime;
}
