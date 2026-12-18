package com.itxinfei.groupbuy.model.base;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("mq_repeat_record")
public class MqRepeatRecord extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("business_no")
	private String businessNo;

}