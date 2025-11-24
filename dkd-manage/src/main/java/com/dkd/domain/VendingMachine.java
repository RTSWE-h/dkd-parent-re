package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import java.util.Date;
import lombok.Data;

/**
 * 设备表
 * @TableName tb_vending_machine
 */
@TableName(value ="tb_vending_machine")
@Data
public class VendingMachine extends BaseEntity {
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 设备编号
     */
    @TableField(value = "inner_code")
    private String innerCode;

    /**
     * 设备容量
     */
    @TableField(value = "channel_max_capacity")
    private Integer channelMaxCapacity;

    /**
     * 点位Id
     */
    @TableField(value = "node_id")
    private Integer nodeId;

    /**
     * 详细地址
     */
    @TableField(value = "addr")
    private String addr;

    /**
     * 上次补货时间
     */
    @TableField(value = "last_supply_time")
    private Date lastSupplyTime;

    /**
     * 商圈类型
     */
    @TableField(value = "business_type")
    private Integer businessType;

    /**
     * 区域Id
     */
    @TableField(value = "region_id")
    private Integer regionId;

    /**
     * 合作商Id
     */
    @TableField(value = "partner_id")
    private Integer partnerId;

    /**
     * 设备型号
     */
    @TableField(value = "vm_type_id")
    private Integer vmTypeId;

    /**
     * 设备状态，0:未投放;1-运营;3-撤机
     */
    @TableField(value = "vm_status")
    private Integer vmStatus;

    /**
     * 运行状态
     */
    @TableField(value = "running_status")
    private String runningStatus;

    /**
     * 经度
     */
    @TableField(value = "longitudes")
    private Double longitudes;

    /**
     * 维度
     */
    @TableField(value = "latitude")
    private Double latitude;

    /**
     * 客户端连接Id,做emq认证用
     */
    @TableField(value = "client_id")
    private String clientId;

    /**
     * 策略id
     */
    @TableField(value = "policy_id")
    private Long policyId;
}
