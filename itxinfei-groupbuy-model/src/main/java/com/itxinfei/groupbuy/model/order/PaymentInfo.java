package com.itxinfei.groupbuy.model.order;

import com.itxinfei.groupbuy.enums.PaymentStatus;
import com.itxinfei.groupbuy.enums.PaymentType;
import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("payment_info")
public class PaymentInfo extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("order_no")
	private String orderNo;

	@TableField("order_id")
	private Long orderId;

	@TableField("user_id")
	private Long userId;

	@TableField("payment_type")
	private PaymentType paymentType;

	@TableField("trade_no")
	private String tradeNo;

	@TableField("total_amount")
	private BigDecimal totalAmount;

	@TableField("subject")
	private String subject;

	@TableField("payment_status")
	private PaymentStatus paymentStatus;

	@TableField("callback_time")
	private Date callbackTime;

	@TableField("callback_content")
	private String callbackContent;

}