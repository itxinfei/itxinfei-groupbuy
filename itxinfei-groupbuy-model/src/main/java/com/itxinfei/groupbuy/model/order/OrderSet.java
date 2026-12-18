package com.itxinfei.groupbuy.model.order;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("order_set")
public class OrderSet extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("seckill_order_overtime")
	private Integer seckillOrderOvertime;

	@TableField("normal_order_overtime")
	private Integer normalOrderOvertime;

	@TableField("confirm_overtime")
	private Integer confirmOvertime;

	@TableField("finish_overtime")
	private Integer finishOvertime;

	@TableField("profit_rate")
	private BigDecimal profitRate;


}