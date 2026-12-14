//
//
package com.atguigu.ssyx.vo.acl;

import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 用户查询实体
 * </p>
 *
 * @author qy
 * @since 2019-11-08
 */
@Data
public class AdminQueryVo implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String username;

	private String name;

}

