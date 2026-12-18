package com.itxinfei.groupbuy.enums.user;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("driver")
public class Driver extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("name")
	private String name;

	@TableField("phone")
	private String phone;

	@TableField("ware_id")
	private Long wareId;

}