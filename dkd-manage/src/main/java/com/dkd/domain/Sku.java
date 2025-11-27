package com.dkd.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dkd.common.core.domain.BaseEntity;
import java.util.Date;
import lombok.Data;

/**
 * 商品表
 * @TableName tb_sku
 */
@TableName(value ="tb_sku")
@Data
public class Sku extends BaseEntity {
    /**
     * 主键
     */
    @TableId(value = "sku_id", type = IdType.AUTO)
    private Long skuId;

    /**
     * 商品名称
     */
    @TableField(value = "sku_name")
    private String skuName;

    /**
     * 商品图片
     */
    @TableField(value = "sku_image")
    private String skuImage;

    /**
     * 品牌
     */
    @TableField(value = "brand_Name")
    private String brandName;

    /**
     * 规格(净含量)
     */
    @TableField(value = "unit")
    private String unit;

    /**
     * 商品价格，单位分
     */
    @TableField(value = "price")
    private Integer price;

    /**
     * 商品类型Id
     */
    @TableField(value = "class_id")
    private Integer classId;

    /**
     * 是否打折促销
     */
    @TableField(value = "is_discount")
    private Integer isDiscount;
}
