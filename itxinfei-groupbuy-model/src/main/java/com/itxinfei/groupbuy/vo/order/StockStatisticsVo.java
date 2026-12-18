package com.itxinfei.groupbuy.vo.order;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

@Data
public class StockStatisticsVo implements Serializable {

    private Long skuId;

    private String price;

    @TableField("sale")
    private Integer sale;
}
