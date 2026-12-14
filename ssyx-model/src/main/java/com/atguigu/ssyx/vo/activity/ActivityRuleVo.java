package com.atguigu.ssyx.vo.activity;

import com.atguigu.ssyx.model.activity.ActivityRule;
import com.atguigu.ssyx.model.activity.ActivitySku;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class ActivityRuleVo implements Serializable {
   
   private static final long serialVersionUID = 1L;

   private Long activityId;
   
   private List<ActivityRule> activityRuleList;

   private List<ActivitySku> activitySkuList;

   private List<Long> couponIdList;

}