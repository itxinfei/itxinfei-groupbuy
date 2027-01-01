package com.itxinfei.groupbuy.vo.user;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * <p>
 * UserAddress
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 */
@Data
public class LeaderAddressVo {

	private Long userId;

	private Long leaderId;

	private String leaderName;

	private String leaderPhone;

	private Long wareId;

	private String takeName;

	private String province;

	private String city;

	private String district;

	private String detailAddress;

	private String longitude;

	private String latitude;

	private String storePath;

}

