package com.itxinfei.groupbuy.model.product;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("comment")
public class Comment extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("sku_id")
	private Long skuId;

	@TableField("sku_name")
	private String skuName;

	@TableField("nick_name")
	private String nickName;

	@TableField("icon")
	private String icon;

	@TableField("star")
	private Boolean star;

	@TableField("ip")
	private String ip;

	@TableField("status")
	private Boolean status;

	@TableField("follow_count")
	private Integer followCount;

	@TableField("reply_count")
	private Integer replyCount;

	@TableField("resources")
	private String resources;

	@TableField("content")
	private String content;

	@TableField("type")
	private Integer type;

}