package com.itxinfei.groupbuy.model.sys;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("ware")
public class Ware extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("name")
	private String name;

	@TableField("province")
	private String province;

	@TableField("city")
	private String city;

	@TableField("district")
	private String district;

	@TableField("detail_address")
	private String detailAddress;

	@TableField("longitude")
	private String longitude;

	@TableField("latitude")
	private String latitude;

}