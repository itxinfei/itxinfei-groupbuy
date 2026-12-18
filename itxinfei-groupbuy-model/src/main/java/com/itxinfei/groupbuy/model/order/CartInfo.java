package com.itxinfei.groupbuy.model.order;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class CartInfo extends BaseEntity {

	private static final long serialVersionUID = 1L;

	private Long userId;

	private Long categoryId;

	private Integer skuType;

	private Integer isNewPerson;

	private String skuName;

	private Long skuId;

	private BigDecimal cartPrice;

	private Integer skuNum;

	private Integer perLimit;

	private String imgUrl;

	private Integer isChecked;

	private Integer status;

	@JsonFormat(pattern = "HH:mm:ss")
	private Date startTime;

	@JsonFormat(pattern = "HH:mm:ss")
	private Date endTime;

	private Long wareId;

	private Integer currentBuyNum = 0;

}