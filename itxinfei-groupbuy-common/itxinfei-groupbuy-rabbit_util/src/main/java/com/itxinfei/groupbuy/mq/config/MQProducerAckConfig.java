package com.itxinfei.groupbuy.mq.config;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.ReturnedMessage;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

/**
 * RabbitMQ 生产端确认 / 退回回调
 *
 * <p>Spring AMQP 4 起 {@code RabbitTemplate.ReturnCallback#returnedMessage(Message, int, String, String, String)}
 * 已被 {@code ReturnsCallback#returnedMessage(ReturnedMessage)} 取代。</p>
 */
@Component
public class MQProducerAckConfig implements RabbitTemplate.ReturnsCallback, RabbitTemplate.ConfirmCallback {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(MQProducerAckConfig.class);

    // 我们发送消息使用的是 RabbitTemplate 对象
    // 如果不做设置，当前的 RabbitTemplate 与这个配置类没有任何关系
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostConstruct
    public void init() {
        rabbitTemplate.setReturnsCallback(this);
        rabbitTemplate.setConfirmCallback(this);
    }

    /**
     * 表示消息是否正确发送到了交换机上
     *
     * @param correlationData 消息的载体
     * @param ack             是否发送到交换机上
     * @param cause           原因
     */
    @Override
    public void confirm(CorrelationData correlationData, boolean ack, String cause) {
        if (ack) {
            log.info("消息发送成功！");
        } else {
            log.info("消息发送失败！" + cause);
        }
    }

    /**
     * 消息如果没有正确路由到队列，则会走这个方法；正常投递则不触发
     */
    @Override
    public void returnedMessage(ReturnedMessage returned) {
        Message message = returned.getMessage();
        log.info("消息主体: " + new String(message.getBody()));
        log.info("应答码: " + returned.getReplyCode());
        log.info("描述：" + returned.getReplyText());
        log.info("消息使用的交换器 exchange : " + returned.getExchange());
        log.info("消息使用的路由键 routing : " + returned.getRoutingKey());
    }
}