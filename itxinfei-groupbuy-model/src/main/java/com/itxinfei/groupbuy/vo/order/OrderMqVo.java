package com.itxinfei.groupbuy.vo.order;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * OrderDetailActivity
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 */
@Data
public class OrderMqVo implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String orderNo;

	private Long leaderId;

	private BigDecimal commissionAmount;

	private List<OrderItemMqVo> orderItemMqVoList;


}

