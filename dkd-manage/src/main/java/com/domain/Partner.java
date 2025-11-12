package com.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 合作商表
 * @TableName tb_partner
 */
@TableName(value ="tb_partner")
@Data
public class Partner {
    /**
     * 合作商ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 合作商名称
     */
    @TableField(value = "partner_name")
    private String partner_name;

    /**
     * 联系人
     */
    @TableField(value = "contact_person")
    private String contact_person;

    /**
     * 联系电话
     */
    @TableField(value = "contact_phone")
    private String contact_phone;

    /**
     * 分成比例(%)
     */
    @TableField(value = "profit_share")
    private Integer profit_share;

    /**
     * 账号
     */
    @TableField(value = "account")
    private String account;

    /**
     * 密码
     */
    @TableField(value = "password")
    private String password;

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