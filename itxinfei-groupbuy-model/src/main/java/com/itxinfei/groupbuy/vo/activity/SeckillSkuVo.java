package com.itxinfei.groupbuy.vo.activity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class SeckillSkuVo implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long seckillSkuId;

	private Long skuId;

	private String skuName;

	private String imgUrl;

	private BigDecimal seckillPrice;

	private Integer seckillStock;

	private Integer seckillLimit;

	private Integer seckillSale;

	private String timeName;

	@JsonFormat(pattern = "HH:mm:ss")
	private Date startTime;

	@JsonFormat(pattern = "HH:mm:ss")
	private Date endTime;

	@TableField(exist = false)
	private Integer timeStaus;

}