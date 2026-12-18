package com.itxinfei.groupbuy.vo.acl;

import lombok.Data;

import java.io.Serializable;

@Data
public class AdminLoginVo implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long adminId;

	private String name;

	private Long wareId;

}