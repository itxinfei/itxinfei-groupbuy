package com.itxinfei.groupbuy.model.order;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("order_return_reason")
public class OrderReturnReason extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("name")
	private String name;

	@TableField("sort")
	private Integer sort;

	@TableField("status")
	private Integer status;

}