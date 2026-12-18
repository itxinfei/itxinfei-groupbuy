package com.itxinfei.groupbuy.vo.user;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.util.Date;

@Data
public class LeaderQueryVo {

	private Integer checkStatus;

	private String keyword;

	private String province;

	private String city;

	private String district;

}

