package com.itxinfei.groupbuy.order.controller;


import com.itxinfei.groupbuy.common.auth.AuthContextHolder;
import com.itxinfei.groupbuy.common.result.Result;
import com.itxinfei.groupbuy.common.result.ResultCodeEnum;
import com.itxinfei.groupbuy.model.order.OrderInfo;
import com.itxinfei.groupbuy.order.service.OrderInfoService;
import com.itxinfei.groupbuy.vo.order.OrderConfirmVo;
import com.itxinfei.groupbuy.vo.order.OrderSubmitVo;
import com.itxinfei.groupbuy.vo.order.OrderUserQueryVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

/**
 * <p>
 * 订单 前端控制器
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2023-04-18
 */
@RestController
@RequestMapping(value="/api/order")
public class OrderInfoController {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(OrderInfoController.class);

    @Autowired
    private OrderInfoService orderInfoService;

    //订单查询
    @GetMapping("auth/findUserOrderPage/{page}/{limit}")
    public Result findUserOrderPage(
            @PathVariable Long page,
            @PathVariable Long limit,
            OrderUserQueryVo orderUserQueryVo) {
        //获取userId
        Long userId = AuthContextHolder.getUserId();
        orderUserQueryVo.setUserId(userId);

        //分页查询条件
        Page<OrderInfo> pageParam = new Page<>(page,limit);
        IPage<OrderInfo> pageModel = orderInfoService.getOrderInfoByUserIdPage(pageParam,orderUserQueryVo);
        return Result.ok(pageModel);
    }

    @GetMapping("/queryPayStatus/{orderNo}")
    public Result queryPayStatus(
            @PathVariable("orderNo") String orderNo) {
        log.info(new Date().toLocaleString());
        for (int i = 0; i <=3; i++) {
            if(i==3) {
                return Result.ok(ResultCodeEnum.SUCCESS);
            }
        }
        return Result.ok(ResultCodeEnum.URL_ENCODE_ERROR);
    }

    @GetMapping("auth/confirmOrder")
    public Result confirm() {
        OrderConfirmVo orderConfirmVo = orderInfoService.confirmOrder();
        return Result.ok(orderConfirmVo);
    }

    @PostMapping("auth/submitOrder")
    public Result submitOrder(@RequestBody OrderSubmitVo orderParamVo) {
        Long orderId = orderInfoService.submitOrder(orderParamVo);
        return Result.ok(orderId);
    }

    @GetMapping("auth/getOrderInfoById/{orderId}")
    public Result getOrderInfoById(@PathVariable("orderId") Long orderId){
        OrderInfo orderInfo = orderInfoService.getOrderInfoById(orderId);
        return Result.ok(orderInfo);
    }

    //根据orderNo查询订单信息
    @GetMapping("inner/getOrderInfo/{orderNo}")
    public OrderInfo getOrderInfo(@PathVariable("orderNo") String orderNo) {
        OrderInfo orderInfo = orderInfoService.getOrderInfoByOrderNo(orderNo);
        return orderInfo;
    }
}

