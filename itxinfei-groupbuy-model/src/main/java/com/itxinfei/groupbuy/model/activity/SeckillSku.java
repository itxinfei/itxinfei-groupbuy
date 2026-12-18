package com.itxinfei.groupbuy.model.activity;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.itxinfei.groupbuy.model.product.SkuInfo;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("seckill_sku")
public class SeckillSku extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("seckill_id")
	private Long seckillId;

	@TableField("seckill_time_id")
	private Long seckillTimeId;

	@TableField("sku_id")
	private Long skuId;

	@TableField("sku_name")
	private String skuName;

	@TableField("img_url")
	private String imgUrl;

	@TableField("seckill_price")
	private BigDecimal seckillPrice;

	@TableField("seckill_stock")
	private Integer seckillStock;

	@TableField("seckill_limit")
	private Integer seckillLimit;

	@TableField("seckill_sale")
	private Integer seckillSale;

	@TableField("seckill_sort")
	private Integer seckillSort;

	@TableField(exist = false)
	private SkuInfo skuInfo;

}