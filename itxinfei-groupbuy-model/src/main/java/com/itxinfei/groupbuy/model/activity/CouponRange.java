package com.itxinfei.groupbuy.model.activity;

import com.itxinfei.groupbuy.enums.CouponRangeType;
import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * CouponRange
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("coupon_range")
public class CouponRange extends BaseEntity {
	
	private static final long serialVersionUID = 1L;
	
	@TableField("coupon_id")
	private Long couponId;

	@TableField("range_type")
	private CouponRangeType rangeType;

	@TableField("range_id")
	private Long rangeId;

}

