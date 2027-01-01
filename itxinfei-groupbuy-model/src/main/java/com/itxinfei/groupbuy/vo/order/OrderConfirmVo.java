package com.itxinfei.groupbuy.vo.order;

import com.itxinfei.groupbuy.model.activity.CouponInfo;
import com.itxinfei.groupbuy.vo.user.LeaderAddressVo;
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
public class OrderConfirmVo implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String orderNo;

	private LeaderAddressVo leaderAddressVo;
	
	private List<CartInfoVo> carInfoVoList;

    private List<CouponInfo> couponInfoList;

	private BigDecimal activityReduceAmount;

	private BigDecimal couponReduceAmount;

	private BigDecimal originalTotalAmount;

	private BigDecimal totalAmount;

}

