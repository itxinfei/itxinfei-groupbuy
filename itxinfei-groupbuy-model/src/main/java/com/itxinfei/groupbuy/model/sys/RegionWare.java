package com.itxinfei.groupbuy.model.sys;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("region_ware")
public class RegionWare extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("region_id")
	private Long regionId;

	@TableField("region_name")
	private String regionName;

	@TableField("ware_id")
	private Long wareId;

	@TableField("ware_name")
	private String wareName;

	@TableField("status")
	private Integer status;

}