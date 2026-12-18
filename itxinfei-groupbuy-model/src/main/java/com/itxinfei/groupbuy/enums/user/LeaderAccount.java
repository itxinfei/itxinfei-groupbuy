package com.itxinfei.groupbuy.enums.user;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("leader_account")
public class LeaderAccount extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("leader_id")
	private Long leaderId;

	@TableField("total_amount")
	private BigDecimal totalAmount;

	@TableField("available_amount")
	private BigDecimal availableAmount;

	@TableField("frozen_amount")
	private BigDecimal frozenAmount;

}