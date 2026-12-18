package com.itxinfei.groupbuy.model.product;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("attr")
public class Attr extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("name")
	private String name;

	@TableField("input_type")
	private Integer inputType;

	@TableField("select_list")
	private String selectList;

	@TableField("attr_group_id")
	private Long attrGroupId;

}