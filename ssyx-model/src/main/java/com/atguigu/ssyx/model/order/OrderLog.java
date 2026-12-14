package com.atguigu.ssyx.model.order;

import com.atguigu.ssyx.enums.ProcessStatus;
import com.atguigu.ssyx.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("order_log")
public class OrderLog extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("order_id")
	private Long orderId;

	@TableField("operate_user")
	private String operateUser;

	@TableField("process_status")
	private ProcessStatus processStatus;

	@TableField("note")
	private String note;

}