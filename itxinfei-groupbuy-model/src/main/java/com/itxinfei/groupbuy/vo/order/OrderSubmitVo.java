package com.itxinfei.groupbuy.vo.order;

import lombok.Data;

@Data
public class OrderSubmitVo {

	private String orderNo;

	private Long userId;

	private Long leaderId;

	private String receiverName;

	private String receiverPhone;

	private Long couponId;

//	@ApiModelProperty("购买的sku信息")
//	private List<Long> skuIdList;
}

