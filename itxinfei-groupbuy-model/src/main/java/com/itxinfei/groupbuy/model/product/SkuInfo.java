package com.itxinfei.groupbuy.model.product;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("sku_info")
public class SkuInfo extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("category_id")
	private Long categoryId;

	@TableField("attr_group_id")
	private Long attrGroupId;

	@TableField("sku_type")
	private Integer skuType;

	@TableField("sku_name")
	private String skuName;

	@TableField("img_url")
	private String imgUrl;

	@TableField("per_limit")
	private Integer perLimit;

	@TableField("publish_status")
	private Integer publishStatus;

	@TableField("check_status")
	private Integer checkStatus;

	@TableField("is_new_person")
	private Integer isNewPerson;

	@TableField("sort")
	private Integer sort;

	@TableField("sku_code")
	private String skuCode;

	@TableField("price")
	private BigDecimal price;

	@TableField("market_price")
	private BigDecimal marketPrice;

	@TableField("stock")
	private Integer stock;

	@TableField("lock_stock")
	private Integer lockStock;

	@TableField("low_stock")
	private Integer lowStock;

	@TableField("sale")
	private Integer sale;

	@TableField("ware_id")
	private Long wareId;
}