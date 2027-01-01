//
//
package com.itxinfei.groupbuy.model.acl;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.List;

/**
 * <p>
 * 权限
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2019-11-08
 */
@Data
@TableName("permission")
public class Permission extends BaseEntity {
	
	private static final long serialVersionUID = 1L;

	@TableField("pid")
	private Long pid;

	@TableField("name")
	private String name;

	@TableField("code")
	private String code;

	@TableField("to_code")
	private String toCode;

	@TableField("type")
	private Integer type;

	@TableField("status")
	private Integer status;

	@TableField(exist = false)
	private Integer level;

	@TableField(exist = false)
	private List<Permission> children;

	@TableField(exist = false)
	private boolean isSelect;

}

