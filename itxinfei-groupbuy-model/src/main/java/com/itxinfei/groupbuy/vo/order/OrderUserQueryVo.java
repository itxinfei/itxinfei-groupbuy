package com.itxinfei.groupbuy.vo.order;

import com.itxinfei.groupbuy.enums.OrderStatus;
import lombok.Data;

@Data
public class OrderUserQueryVo {

	private Long userId;

	private OrderStatus orderStatus;

}

