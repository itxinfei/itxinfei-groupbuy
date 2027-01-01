package com.itxinfei.groupbuy.model.activity;

import com.itxinfei.groupbuy.enums.CouponStatus;
import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * CouponUse
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("coupon_use")
public class CouponUse extends BaseEntity {
	
	private static final long serialVersionUID = 1L;
	
	@TableField("coupon_id")
	private Long couponId;

	@TableField("user_id")
	private Long userId;

	@TableField("order_id")
	private Long orderId;

	@TableField("coupon_status")
	private CouponStatus couponStatus;

	@TableField("get_time")
	private Date getTime;

	@TableField("using_time")
	private Date usingTime;

	@TableField("used_time")
	private Date usedTime;

	@TableField("expire_time")
	private Date expireTime;

}

