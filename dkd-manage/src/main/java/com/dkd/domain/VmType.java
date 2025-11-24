package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * 设备类型表
 * @TableName tb_vm_type
 */
@TableName(value ="tb_vm_type")
@Data
public class VmType extends BaseEntity {
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 型号名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 型号编码
     */
    @TableField(value = "model")
    private String model;

    /**
     * 设备图片
     */
    @TableField(value = "image")
    private String image;

    /**
     * 货道行
     */
    @TableField(value = "vm_row")
    private Integer vmRow;

    /**
     * 货道列
     */
    @TableField(value = "vm_col")
    private Integer vmCol;

    /**
     * 设备容量
     */
    @TableField(value = "channel_max_capacity")
    private Integer channelMaxCapacity;
}
