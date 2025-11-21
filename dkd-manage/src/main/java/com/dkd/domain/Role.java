package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * 工单角色表
 * @TableName tb_role
 */
@TableName(value ="tb_role")
@Data
public class Role extends BaseEntity {
    /**
     * 
     */
    @TableId(value = "role_id", type = IdType.AUTO)
    private Integer roleId;

    /**
     * 角色编码

     */
    @TableField(value = "role_code")
    private String roleCode;

    /**
     * 角色名称

     */
    @TableField(value = "role_name")
    private String roleName;
}
