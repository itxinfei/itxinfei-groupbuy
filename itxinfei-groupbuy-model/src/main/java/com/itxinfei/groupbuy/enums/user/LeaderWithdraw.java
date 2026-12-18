package com.itxinfei.groupbuy.enums.user;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("leader_withdraw")
public class LeaderWithdraw extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("leader_id")
	private String leaderId;

	@TableField("merchant_amount")
	private String merchantAmount;

	@TableField("merchant_status")
	private String merchantStatus;

	@TableField("fail_reason")
	private String failReason;

	@TableField("payment_method")
	private String paymentMethod;

	@TableField("bank_name")
	private String bankName;

	@TableField("bank_account_no")
	private String bankAccountNo;

	@TableField("bank_account_name")
	private String bankAccountName;

	@TableField("wechat_id")
	private String wechatId;

	@TableField("withdraw_time")
	private Date withdrawTime;

	@TableField("verify_time")
	private Date verifyTime;

	@TableField("transfer_time")
	private Date transferTime;

	@TableField("withdraw_no")
	private String withdrawNo;

	@TableField("reject_reason")
	private String rejectReason;

	@TableField("complete_time")
	private Date completeTime;

	@TableField("payment_amount")
	private String paymentAmount;

	@TableField("tax_amount")
	private String taxAmount;

	@TableField("memo")
	private String memo;

}