package com.itxinfei.groupbuy.vo.user;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserLoginVo implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long userId;

	private String photoUrl;

	private String nickName;

	private String openId;

	private Integer isNew;

	private Long leaderId;

	private Long wareId;

}