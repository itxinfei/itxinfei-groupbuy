package com.itxinfei.groupbuy.model.product;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("category")
public class Category extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("name")
	private String name;

	@TableField("img_url")
	private String imgUrl;

	@TableField("parent_id")
	private Long parentId;

	@TableField("status")
	private Integer status;

	@TableField("sort")
	private Integer sort;

}