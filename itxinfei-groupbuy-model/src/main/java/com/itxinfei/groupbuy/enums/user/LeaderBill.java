package com.itxinfei.groupbuy.enums.user;

import com.itxinfei.groupbuy.enums.BillType;
import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("leader_bill")
public class LeaderBill extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("leader_id")
	private Long leaderId;

	@TableField("bill_type")
	private BillType billType;

	@TableField("business_no")
	private String businessNo;

	@TableField("bill_time")
	private Date billTime;

	@TableField("bill_amount")
	private BigDecimal billAmount;

	@TableField("bill_no")
	private String billNo;

	@TableField("bill_desc")
	private String billDesc;

	@TableField("balance_before")
	private BigDecimal balanceBefore;

	@TableField("balance_after")
	private BigDecimal balanceAfter;

	@TableField("bill_status")
	private Integer billStatus;

}