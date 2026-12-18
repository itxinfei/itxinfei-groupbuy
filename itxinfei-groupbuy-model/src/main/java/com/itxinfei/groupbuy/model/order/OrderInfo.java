package com.itxinfei.groupbuy.model.order;

import com.itxinfei.groupbuy.enums.OrderStatus;
import com.itxinfei.groupbuy.enums.ProcessStatus;
import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@TableName("order_info")
public class OrderInfo extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("user_id")
	private Long userId;

	@TableField("nick_name")
	private String nickName;

	@TableField("order_no")
	private String orderNo;

	@TableField("coupon_id")
	private Long couponId;

	@TableField("total_amount")
	private BigDecimal totalAmount;

	@TableField("activity_amount")
	private BigDecimal activityAmount;

	@TableField("coupon_amount")
	private BigDecimal couponAmount;

	@TableField("original_total_amount")
	private BigDecimal originalTotalAmount;

	@TableField("feight_fee")
	private BigDecimal feightFee;

	@TableField("feight_fee_reduce")
	private BigDecimal feightFeeReduce;

	@TableField("refundable_time")
	private Date refundableTime;

	@TableField("pay_type")
	private Integer payType;

	@TableField("source_type")
	private Integer sourceType;

	@TableField("order_status")
	private OrderStatus orderStatus;

	@TableField("process_status")
	private ProcessStatus processStatus;

	@TableField("leader_id")
	private Long leaderId;

	@TableField("leader_name")
	private String leaderName;

	@TableField("leader_phone")
	private String leaderPhone;

	@TableField("take_name")
	private String takeName;

	@TableField("receiver_name")
	private String receiverName;

	@TableField("receiver_phone")
	private String receiverPhone;

	@TableField("receiver_post_code")
	private String receiverPostCode;

	@TableField("receiver_province")
	private String receiverProvince;

	@TableField("receiver_city")
	private String receiverCity;

	@TableField("receiver_district")
	private String receiverDistrict;

	@TableField("receiver_address")
	private String receiverAddress;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@TableField("payment_time")
	private Date paymentTime;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@TableField("delivery_time")
	private Date deliveryTime;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@TableField("take_time")
	private Date takeTime;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@TableField("receive_time")
	private Date receiveTime;

	@TableField("remark")
	private String remark;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@TableField("cancel_time")
	private Date cancelTime;

	@TableField("cancel_reason")
	private String cancelReason;

	@TableField("ware_id")
	private Long wareId;

	@TableField("commission_amount")
	private BigDecimal commissionAmount;

	@TableField(exist = false)
	private List<OrderItem> orderItemList;

}