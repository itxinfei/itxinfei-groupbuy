package com.itxinfei.groupbuy.model.order;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("refund_info")
public class RefundInfo extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("out_trade_no")
	private String outTradeNo;

	@TableField("order_id")
	private Long orderId;

	@TableField("sku_id")
	private Long skuId;

	@TableField("payment_type")
	private String paymentType;

	@TableField("trade_no")
	private String tradeNo;

	@TableField("total_amount")
	private String totalAmount;

	@TableField("subject")
	private String subject;

	@TableField("refund_status")
	private String refundStatus;

	@TableField("callback_time")
	private Date callbackTime;

	@TableField("callback_content")
	private String callbackContent;

}