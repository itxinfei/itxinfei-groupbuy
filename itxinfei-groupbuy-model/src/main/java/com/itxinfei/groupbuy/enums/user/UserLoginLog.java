package com.itxinfei.groupbuy.enums.user;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user_login_log")
public class UserLoginLog extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("user_id")
	private Long userId;

	@TableField("ip")
	private String ip;

	@TableField("city")
	private String city;

	@TableField("type")
	private Boolean type;

}