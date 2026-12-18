package com.itxinfei.groupbuy.model.sys;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("region")
public class Region extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("parent_id")
	private Long parentId;

	@TableField("name")
	private String name;

	@TableField(exist = false)
	private boolean hasChildren;

}