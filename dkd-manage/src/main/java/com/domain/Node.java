package com.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 点位表
 * @TableName tb_node
 */
@TableName(value ="tb_node")
@Data
public class Node {
    /**
     * 点位ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 点位名称
     */
    @TableField(value = "node_name")
    private String node_name;

    /**
     * 详细地址
     */
    @TableField(value = "address")
    private String address;

    /**
     * 商圈类型(1:商业区,2:住宅区,3:工业区,4:景区,5:交通枢纽)
     */
    @TableField(value = "business_type")
    private Integer business_type;

    /**
     * 所属区域ID
     */
    @TableField(value = "region_id")
    private Integer region_id;

    /**
     * 所属合作商ID
     */
    @TableField(value = "partner_id")
    private Integer partner_id;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private Date create_time;

    /**
     * 修改时间
     */
    @TableField(value = "update_time")
    private Date update_time;

    /**
     * 创建人
     */
    @TableField(value = "create_by")
    private String create_by;

    /**
     * 修改人
     */
    @TableField(value = "update_by")
    private String update_by;

    /**
     * 备注
     */
    @TableField(value = "remark")
    private String remark;
}