//
//
package com.itxinfei.groupbuy.vo.acl;

import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 用户查询实体
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2019-11-08
 */
@Data
public class AdminQueryVo implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String username;

	private String name;

}

