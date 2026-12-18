package com.itxinfei.groupbuy.mq.constant;

public class MqConst {
    /**
     * 消息补偿
     */
    public static final String MQ_KEY_PREFIX = "itxinfei-groupbuy.mq:list";
    public static final int RETRY_COUNT = 3;

    /**
     * 商品上下架
     */
    public static final String EXCHANGE_GOODS_DIRECT = "itxinfei-groupbuy.goods.direct";
    public static final String ROUTING_GOODS_UPPER = "itxinfei-groupbuy.goods.upper";
    public static final String ROUTING_GOODS_LOWER = "itxinfei-groupbuy.goods.lower";
    //队列
    public static final String QUEUE_GOODS_UPPER  = "itxinfei-groupbuy.goods.upper";
    public static final String QUEUE_GOODS_LOWER  = "itxinfei-groupbuy.goods.lower";

    /**
     * 团长上下线
     */
    public static final String EXCHANGE_LEADER_DIRECT = "itxinfei-groupbuy.leader.direct";
    public static final String ROUTING_LEADER_UPPER = "itxinfei-groupbuy.leader.upper";
    public static final String ROUTING_LEADER_LOWER = "itxinfei-groupbuy.leader.lower";
    //队列
    public static final String QUEUE_LEADER_UPPER  = "itxinfei-groupbuy.leader.upper";
    public static final String QUEUE_LEADER_LOWER  = "itxinfei-groupbuy.leader.lower";

    //订单
    public static final String EXCHANGE_ORDER_DIRECT = "itxinfei-groupbuy.order.direct";
    public static final String ROUTING_ROLLBACK_STOCK = "itxinfei-groupbuy.rollback.stock";
    public static final String ROUTING_MINUS_STOCK = "itxinfei-groupbuy.minus.stock";

    public static final String ROUTING_DELETE_CART = "itxinfei-groupbuy.delete.cart";
    //解锁普通商品库存
    public static final String QUEUE_ROLLBACK_STOCK = "itxinfei-groupbuy.rollback.stock";
    public static final String QUEUE_SECKILL_ROLLBACK_STOCK = "itxinfei-groupbuy.seckill.rollback.stock";
    public static final String QUEUE_MINUS_STOCK = "itxinfei-groupbuy.minus.stock";
    public static final String QUEUE_DELETE_CART = "itxinfei-groupbuy.delete.cart";

    //支付
    public static final String EXCHANGE_PAY_DIRECT = "itxinfei-groupbuy.pay.direct";
    public static final String ROUTING_PAY_SUCCESS = "itxinfei-groupbuy.pay.success";
    public static final String QUEUE_ORDER_PAY  = "itxinfei-groupbuy.order.pay";
    public static final String QUEUE_LEADER_BILL  = "itxinfei-groupbuy.leader.bill";

    //取消订单
    public static final String EXCHANGE_CANCEL_ORDER_DIRECT = "itxinfei-groupbuy.cancel.order.direct";
    public static final String ROUTING_CANCEL_ORDER = "itxinfei-groupbuy.cancel.order";
    //延迟取消订单队列
    public static final String QUEUE_CANCEL_ORDER  = "itxinfei-groupbuy.cancel.order";

    /**
     * 定时任务
     */
    public static final String EXCHANGE_DIRECT_TASK = "itxinfei-groupbuy.exchange.direct.task";
    public static final String ROUTING_TASK_23 = "itxinfei-groupbuy.task.23";
    //队列
    public static final String QUEUE_TASK_23  = "itxinfei-groupbuy.queue.task.23";
}