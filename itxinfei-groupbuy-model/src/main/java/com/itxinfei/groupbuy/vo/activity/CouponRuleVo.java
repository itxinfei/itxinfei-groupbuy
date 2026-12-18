package com.itxinfei.groupbuy.vo.activity;

import com.itxinfei.groupbuy.enums.CouponRangeType;
import com.itxinfei.groupbuy.model.activity.CouponRange;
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