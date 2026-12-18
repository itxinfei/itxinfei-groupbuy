package com.itxinfei.groupbuy.model.product;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * SpuPoster
 * </p>
 *

 */
@Data
@TableName("sku_poster")
public class SkuPoster extends BaseEntity {
	
	private static final long serialVersionUID = 1L;
	
	@TableField("sku_id")
	private Long skuId;

	@TableField("img_name")
	private String imgName;

	@TableField("img_url")
	private String imgUrl;

}

