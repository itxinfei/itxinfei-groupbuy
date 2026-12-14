package com.atguigu.ssyx.vo.order;

import com.atguigu.ssyx.enums.OrderStatus;
import lombok.Data;

@Data
public class OrderUserQueryVo {

	private Long userId;

	private OrderStatus orderStatus;

}

