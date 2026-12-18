package com.itxinfei.groupbuy.model.activity;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("seckill_sku_notice")
public class SeckillSkuNotice extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("user_id")
	private Long userId;

	@TableField("sku_id")
	private Long skuId;

	@TableField("session_id")
	private Long sessionId;

	@TableField("subcribe_time")
	private Date subcribeTime;

	@TableField("send_time")
	private Date sendTime;

	@TableField("notice_type")
	private Boolean noticeType;

}