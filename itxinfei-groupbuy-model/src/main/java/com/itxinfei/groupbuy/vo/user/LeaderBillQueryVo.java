package com.itxinfei.groupbuy.vo.user;

import lombok.Data;
import java.util.Date;

@Data
public class LeaderBillQueryVo {
	
	private String leaderId;

	private String billType;

	private String businessNo;

	private Date billTime;

	private String billAmount;

	private String billNo;

	private String billDesc;

	private String balanceBefore;

	private String balanceAfter;

	private Integer billStatus;

	private Date createTime;

}

