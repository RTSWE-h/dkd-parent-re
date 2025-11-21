package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import java.util.Date;
import lombok.Data;

/**
 * 工单员工表
 * @TableName tb_emp
 */
@TableName(value ="tb_emp")
@Data
public class Emp extends BaseEntity {
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 员工名称
     */
    @TableField(value = "user_name")
    private String userName;

    /**
     * 所属区域Id
     */
    @TableField(value = "region_id")
    private Integer regionId;

    /**
     * 区域名称
     */
    @TableField(value = "region_name")
    private String regionName;

    /**
     * 角色id
     */
    @TableField(value = "role_id")
    private Integer roleId;

    /**
     * 角色编号
     */
    @TableField(value = "role_code")
    private String roleCode;

    /**
     * 角色名称
     */
    @TableField(value = "role_name")
    private String roleName;

    /**
     * 联系电话
     */
    @TableField(value = "mobile")
    private String mobile;

    /**
     * 员工头像
     */
    @TableField(value = "image")
    private String image;

    /**
     * 是否启用
     */
    @TableField(value = "status")
    private Integer status;

}
