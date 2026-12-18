package com.itxinfei.groupbuy.vo.product;

import lombok.Data;

import java.io.Serializable;

@Data
public class SkuStockVo implements Serializable {

	private Long skuId;

	private Integer skuType;

	private Integer stockNum;

}

