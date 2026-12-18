package com.itxinfei.groupbuy.vo.activity;

import lombok.Data;
import java.util.Date;

@Data
public class SeckillSkuNoticeVo {
	
	private Long memberId;

	private Long skuId;

	private Long sessionId;

	private Date subcribeTime;

	private Date sendTime;

	private Boolean noticeType;

	private Date createTime;

	private Date updateTime;

	private Integer isDeleted;


}

