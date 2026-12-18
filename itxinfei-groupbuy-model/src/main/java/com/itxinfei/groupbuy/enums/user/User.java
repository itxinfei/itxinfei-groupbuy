package com.itxinfei.groupbuy.enums.user;

import com.itxinfei.groupbuy.enums.UserType;
import com.itxinfei.groupbuy.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user")
public class User extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@TableField("user_type")
	private UserType userType;

	@TableField("photo_url")
	private String photoUrl;

	@TableField("nick_name")
	private String nickName;

	@TableField("id_no")
	private String idNo;

	@TableField("sex")
	private String sex;

	@TableField("phone")
	private String phone;

	@TableField("memo")
	private String memo;

	@TableField("open_id")
	private String openId;

	@TableField("union_id")
	private String unionId;

	@TableField("is_new")
	private Integer isNew;

}