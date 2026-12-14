package com.atguigu.ssyx.vo.order;

import com.atguigu.ssyx.model.activity.CouponInfo;
import com.atguigu.ssyx.vo.user.LeaderAddressVo;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * OrderDetailActivity
 * </p>
 *
 * @author qy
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

