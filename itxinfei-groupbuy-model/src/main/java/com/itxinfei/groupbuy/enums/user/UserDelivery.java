package com.itxinfei.groupbuy.enums.user;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user_delivery")
public class UserDelivery extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("user_id")
	private Long userId;

	@TableField("leader_id")
	private Long leaderId;

	@TableField("ware_id")
	private Long wareId;

	@TableField("is_default")
	private Integer isDefault;

}