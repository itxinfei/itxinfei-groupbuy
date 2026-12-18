package com.itxinfei.groupbuy.model.product;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sku_image")
public class SkuImage extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("sku_id")
	private Long skuId;

	@TableField("img_name")
	private String imgName;

	@TableField("img_url")
	private String imgUrl;

	@TableField("sort")
	private Integer sort;

}