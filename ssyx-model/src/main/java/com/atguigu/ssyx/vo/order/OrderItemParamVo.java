package com.atguigu.ssyx.vo.order;

import com.atguigu.ssyx.enums.SkuType;
import lombok.Data;

import java.io.Serializable;

@Data
public class OrderItemParamVo implements Serializable {

	private static final long serialVersionUID = 1L;

	private SkuType skuType;

	private Long skuId;

	private Integer skuNum;

}