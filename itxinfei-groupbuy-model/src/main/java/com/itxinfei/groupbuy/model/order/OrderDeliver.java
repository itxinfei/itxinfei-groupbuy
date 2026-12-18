package com.itxinfei.groupbuy.model.order;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("order_deliver")
public class OrderDeliver extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("deliver_date")
	private Date deliverDate;

	@TableField("leader_id")
	private Long leaderId;

	@TableField("driver_id")
	private Long driverId;

	@TableField("driver_name")
	private String driverName;

	@TableField("driver_phone")
	private String driverPhone;

	@TableField("status")
	private Integer status;

}