package com.itxinfei.groupbuy.vo.user;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

@Data
public class LeaderVo implements Serializable {

	private static final long serialVersionUID = 1L;

//	@ApiModelProperty(value = "用户id")
//	@TableField("user_id")
//	private Long userId;
//
//	@ApiModelProperty(value = "区域id")
//	@TableField("region_id")
//	private Long regionId;

	@TableField("have_store")
	private Integer haveStore;

	@TableField("take_name")
	private String takeName;

	@TableField("province")
	private Long province;

	@TableField("city")
	private Long city;

	@TableField("district")
	private Long district;

	@TableField("detail_address")
	private String detailAddress;

	@TableField("take_type")
	private String takeType;

	@TableField("work_time")
	private String workTime;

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

	@TableField("longitude")
	private Double longitude;

	@TableField("latitude")
	private Double latitude;

	@TableField("store_path")
	private String storePath;

}