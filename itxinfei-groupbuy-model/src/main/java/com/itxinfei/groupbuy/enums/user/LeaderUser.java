package com.itxinfei.groupbuy.enums.user;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("leader_user")
public class LeaderUser extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("leader_id")
	private String leaderId;

	@TableField("user_id")
	private Long userId;

}