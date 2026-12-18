package com.itxinfei.groupbuy.vo.order;

import com.itxinfei.groupbuy.enums.SkuType;
import lombok.Data;

import java.io.Serializable;

@Data
public class OrderItemParamVo implements Serializable {

	private static final long serialVersionUID = 1L;

	private SkuType skuType;

	private Long skuId;

	private Integer skuNum;

}