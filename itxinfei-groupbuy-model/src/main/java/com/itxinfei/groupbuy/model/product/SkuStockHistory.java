package com.itxinfei.groupbuy.model.product;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("sku_stock_history")
public class SkuStockHistory extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("sku_id")
	private Long skuId;

	@TableField("price")
	private String price;

	@TableField("stock")
	private Integer stock;

	@TableField("sale")
	private Integer sale;

	@TableField("sale_date")
	private Date saleDate;

	@TableField("ware_id")
	private Long wareId;

}