package com.atguigu.ssyx.vo.order;

import com.atguigu.ssyx.enums.OrderStatus;
import lombok.Data;

@Data
public class OrderQueryVo {
	

	private String orderNo;

	private String receiver;

	private OrderStatus orderStatus;

	private Long leaderId;

	private Long wareId;

	private String createTimeBegin;
	private String createTimeEnd;

}

