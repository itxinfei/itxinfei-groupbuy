package com.itxinfei.groupbuy.model.acl;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 用户
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2019-11-08
 */
@Data
@TableName("admin")
public class Admin extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("username")
	private String username;

	@TableField("password")
	private String password;

	@TableField("name")
	private String name;

	@TableField("phone")
	private String phone;

	@TableField("ware_id")
	private Long wareId;

	@TableField(exist = false)
	private String roleName;
}



