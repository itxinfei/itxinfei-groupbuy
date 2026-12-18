package com.itxinfei.groupbuy.vo.product;

import lombok.Data;
import java.util.Date;

@Data
public class WareQueryVo {
	
	private String name;

	private String province;

	private String city;

	private String district;

	private String detailAddress;

	private String longitude;

	private String latitude;

	private Date createTime;

	private Date updateTime;

	private Integer isDeleted;


}

