package com.itxinfei.groupbuy.vo.user;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

@Data
public class WeixinVo implements Serializable {

	private static final long serialVersionUID = 1L;

	private String iv;
	private String encryptedData;
	private String sessionKey;
	private String openId;

}