package com.itxinfei.groupbuy.enums.user;

import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

@Data
@TableName("leader")
public class Leader extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("user_id")
	private Long userId;

	@TableField("region_id")
	private Long regionId;

	@TableField("name")
	private String name;

	@TableField("phone")
	private String phone;

	@TableField("id_no")
	private String idNo;

	@TableField("id_no_url1")
	private String idNoUrl1;

	@TableField("id_no_url2")
	private String idNoUrl2;

	@TableField("take_name")
	private String takeName;

	@TableField("take_type")
	private String takeType;

	@TableField("province")
	private Long province;

	@TableField("city")
	private Long city;

	@TableField("district")
	private Long district;

	@TableField("detail_address")
	private String detailAddress;

	@TableField("longitude")
	private Double longitude;

	@TableField("latitude")
	private Double latitude;

	@TableField("have_store")
	private Integer haveStore;

	@TableField("store_path")
	private String storePath;

	@TableField("work_time")
	private String workTime;

	@TableField("work_status")
	private Integer workStatus;

	@TableField("check_status")
	private Integer checkStatus;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@TableField("check_time")
	private Date checkTime;

	@TableField("check_user")
	private String checkUser;

	@TableField("check_content")
	private String checkContent;

}