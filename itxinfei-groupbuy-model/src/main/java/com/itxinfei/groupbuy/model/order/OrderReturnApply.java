package com.itxinfei.groupbuy.model.order;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("order_return_apply")
public class OrderReturnApply extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("order_id")
	private Long orderId;

	@TableField("leader_id")
	private Long leaderId;

	@TableField("sku_id")
	private Long skuId;

	@TableField("order_sn")
	private String orderSn;

	@TableField("name")
	private String name;

	@TableField("return_amount")
	private String returnAmount;

	@TableField("return_name")
	private String returnName;

	@TableField("return_phone")
	private String returnPhone;

	@TableField("status")
	private Integer status;

	@TableField("handle_time")
	private Date handleTime;

	@TableField("sku_pic")
	private String skuPic;

	@TableField("spu_name")
	private String spuName;

	@TableField("sku_num")
	private Integer skuNum;

	@TableField("sku_price")
	private String skuPrice;

	@TableField("sku_real_price")
	private String skuRealPrice;

	@TableField("reason")
	private String reason;

	@TableField("description")
	private String description;

	@TableField("proof_pics")
	private String proofPics;

	@TableField("handle_note")
	private String handleNote;

	@TableField("handle_man")
	private String handleMan;

	@TableField("receive_man")
	private String receiveMan;

	@TableField("receive_time")
	private Date receiveTime;

	@TableField("receive_note")
	private String receiveNote;

}