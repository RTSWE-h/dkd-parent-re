package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * 合作商表
 * @TableName tb_partner
 */
@TableName(value ="tb_partner")
@Data
public class Partner extends BaseEntity {
    /**
     * 合作商ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 合作商名称
     */
    @TableField(value = "partner_name")
    private String partnerName;

    /**
     * 联系人
     */
    @TableField(value = "contact_person")
    private String contactPerson;

    /**
     * 联系电话
     */
    @TableField(value = "contact_phone")
    private String contactPhone;

    /**
     * 分成比例(%)
     */
    @TableField(value = "profit_share")
    private Integer profitShare;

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
}
