package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * 点位表
 * @TableName tb_node
 */
@TableName(value ="tb_node")
@Data
public class Node extends BaseEntity {
    /**
     * 点位ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 点位名称
     */
    @TableField(value = "node_name")
    private String nodeName;

    /**
     * 详细地址
     */
    @TableField(value = "address")
    private String address;

    /**
     * 商圈类型(1:商业区,2:住宅区,3:工业区,4:景区,5:交通枢纽)
     */
    @TableField(value = "business_type")
    private Integer businessType;

    /**
     * 所属区域ID
     */
    @TableField(value = "region_id")
    private Integer regionId;

    /**
     * 所属合作商ID
     */
    @TableField(value = "partner_id")
    private Integer partnerId;
}
