package com.itxinfei.groupbuy.model.activity;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

@Data
@TableName("seckill_time")
public class SeckillTime extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("name")
	private String name;

	@JsonFormat(pattern = "HH:mm:ss")
	@TableField("start_time")
	private Date startTime;

	@JsonFormat(pattern = "HH:mm:ss")
	private Date endTime;

	@TableField("status")
	private Integer status;

	@TableField(exist = false)
	private Integer timeStaus;

}