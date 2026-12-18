package com.itxinfei.groupbuy.model.product;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("comment_replay")
public class CommentReplay extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("comment_id")
	private Long commentId;

	@TableField("nick_name")
	private String nickName;

	@TableField("icon")
	private String icon;

	@TableField("content")
	private String content;

}