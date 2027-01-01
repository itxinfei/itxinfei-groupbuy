package com.itxinfei.groupbuy.vo.order;

import com.itxinfei.groupbuy.model.activity.ActivityRule;
import com.itxinfei.groupbuy.model.order.CartInfo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * OrderDetailActivity
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 */
@Data
public class CartInfoVo implements Serializable {
	
	private static final long serialVersionUID = 1L;

	/**
	 * 购物项凑单，同一活动对应的最优活动规则
	 */
	private List<CartInfo> cartInfoList;

	private ActivityRule activityRule;


}

