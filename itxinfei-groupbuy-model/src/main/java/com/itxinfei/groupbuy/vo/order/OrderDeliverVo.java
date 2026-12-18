package com.itxinfei.groupbuy.vo.order;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class OrderDeliverVo implements Serializable {

	private static final long serialVersionUID = 1L;

	@JsonFormat(pattern = "yyyy-MM-dd")
	private Date deliverDate;

	private Long leaderId;

	private Long driverId;

	private String driverName;

	private String driverPhone;

	private Integer status;

}