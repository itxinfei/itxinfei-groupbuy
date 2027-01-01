package com.itxinfei.groupbuy.model.activity;

import com.itxinfei.groupbuy.enums.ActivityType;
import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

/**
 * <p>
 * ActivityRule
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 */
@Data
@TableName("activity_rule")
public class ActivityRule extends BaseEntity {
	
	private static final long serialVersionUID = 1L;
	
	@TableField("activity_id")
	private Long activityId;

	@TableField("activity_type")
	private ActivityType activityType;

	@TableField("condition_amount")
	private BigDecimal conditionAmount;

	@TableField("condition_num")
	private Long conditionNum;

	@TableField("benefit_amount")
	private BigDecimal benefitAmount;

	@TableField("benefit_discount")
	private BigDecimal benefitDiscount;

	@TableField(exist = false)
	private Long skuId;

	@TableField(exist = false)
	private BigDecimal reduceAmount;

	@TableField(exist = false)
	private Integer selectType;

	@TableField(exist = false)
	private String ruleDesc;

}

