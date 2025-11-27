package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import java.util.Date;
import lombok.Data;

/**
 * 策略表
 * @TableName tb_policy
 */
@TableName(value ="tb_policy")
@Data
public class Policy extends BaseEntity {
    /**
     * 策略id
     */
    @TableId(value = "policy_id", type = IdType.AUTO)
    private Long policyId;

    /**
     * 策略名称
     */
    @TableField(value = "policy_name")
    private String policyName;

    /**
     * 策略方案，如：80代表8折
     */
    @TableField(value = "discount")
    private Integer discount;
}
