//
//
package com.itxinfei.groupbuy.model.acl;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 角色权限
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2019-11-08
 */
@Data
@TableName("role_permission")
public class RolePermission extends BaseEntity {
	
	private static final long serialVersionUID = 1L;
	
	@TableField("role_id")
	private Long roleId;

	@TableField("permission_id")
	private Long permissionId;

}

