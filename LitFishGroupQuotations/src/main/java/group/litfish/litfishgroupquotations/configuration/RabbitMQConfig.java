package group.litfish.litfishgroupquotations.configuration;

import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String EXCHANGE_SECKILL = "seckill.direct.exchange";
    public static final String QUEUE_ORDER = "seckill.order.queue";
    // 路由键
    public static final String ROUTING_KEY_ORDER = "seckill.order";
    // 死信交换机和队列
    public static final String EXCHANGE_DLX = "seckill.dlx";
    public static final String QUEUE_DLQ = "seckill.dlq";
    public static final String ROUTING_KEY_DLQ = "#"; // 匹配所有路由键


}
