package com.itxinfei.groupbuy.vo.product;

import lombok.Data;

import java.io.Serializable;

@Data
public class SkuStockLockVo implements Serializable {

	private Long skuId;

	private Integer skuNum;

	private Boolean isLock = false;
}

