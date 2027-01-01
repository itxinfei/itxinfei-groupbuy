package com.itxinfei.groupbuy.model.acl;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 用户角色
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2019-11-08
 */
@Data
@TableName("admin_role")
public class AdminRole extends BaseEntity {
	
	private static final long serialVersionUID = 1L;
	
	@TableField("role_id")
	private Long roleId;

	@TableField("admin_id")
	private Long adminId;

}

