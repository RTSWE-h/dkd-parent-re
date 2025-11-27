package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import lombok.Data;

/**
 * 商品类型表
 * @TableName tb_sku_class
 */
@TableName(value ="tb_sku_class")
@Data
public class SkuClass extends BaseEntity {
    /**
     * 主键
     */
    @TableId(value = "class_id", type = IdType.AUTO)
    private Integer classId;

    /**
     * 类别名称
     */
    @TableField(value = "class_name")
    private String className;

    /**
     * 上级id
     */
    @TableField(value = "parent_id")
    private Integer parentId;
}
