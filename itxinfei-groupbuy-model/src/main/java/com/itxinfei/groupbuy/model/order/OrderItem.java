package com.itxinfei.groupbuy.model.order;

import com.itxinfei.groupbuy.enums.SkuType;
import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("order_item")
public class OrderItem extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("order_id")
	private Long orderId;

	@TableField("category_id")
	private Long categoryId;

	@TableField("sku_type")
	private SkuType skuType;

	@TableField("sku_id")
	private Long skuId;

	@TableField("sku_name")
	private String skuName;

	@TableField("img_url")
	private String imgUrl;

	@TableField("sku_price")
	private BigDecimal skuPrice;

	@TableField("sku_num")
	private Integer skuNum;

	@TableField("split_activity_amount")
	private BigDecimal splitActivityAmount;

	@TableField("split_coupon_amount")
	private BigDecimal splitCouponAmount;

	@TableField("split_total_amount")
	private BigDecimal splitTotalAmount;

	@TableField("leader_id")
	private Long leaderId;

}