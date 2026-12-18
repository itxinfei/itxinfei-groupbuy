package com.itxinfei.groupbuy.enums.user;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("leader_bank")
public class LeaderBank extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("leader_id")
	private String leaderId;

	@TableField("account_type")
	private String accountType;

	@TableField("bank_name")
	private String bankName;

	@TableField("bank_account_no")
	private String bankAccountNo;

	@TableField("bank_account_name")
	private String bankAccountName;

	@TableField("wechat_id")
	private String wechatId;

}