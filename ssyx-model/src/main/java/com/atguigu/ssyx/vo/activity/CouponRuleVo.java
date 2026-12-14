package com.atguigu.ssyx.vo.activity;

import com.atguigu.ssyx.enums.CouponRangeType;
import com.atguigu.ssyx.model.activity.CouponRange;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
public class CouponRuleVo implements Serializable {
   
   private static final long serialVersionUID = 1L;

   private Long couponId;

   private CouponRangeType rangeType;

   private BigDecimal amount;

   private BigDecimal conditionAmount;

   private List<CouponRange> couponRangeList;

   private String rangeDesc;

}