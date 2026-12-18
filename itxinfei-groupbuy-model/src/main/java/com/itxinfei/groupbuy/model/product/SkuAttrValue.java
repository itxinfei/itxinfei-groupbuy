package com.itxinfei.groupbuy.model.product;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sku_attr_value")
public class SkuAttrValue extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("sku_id")
	private Long skuId;

	@TableField("attr_id")
	private Long attrId;

	@TableField("attr_name")
	private String attrName;

	@TableField("attr_value")
	private String attrValue;

	@TableField("sort")
	private Integer sort;

}