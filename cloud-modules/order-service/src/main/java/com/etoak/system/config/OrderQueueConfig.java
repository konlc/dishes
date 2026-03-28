package com.etoak.system.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.CustomExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;


// 配置延迟交换机队列
@Configuration
public class OrderQueueConfig {

    public static final String EXCHANGE = "amqp.order";

    public static final String QUEUE = "order";

    public static final String KEY = "order";

    // 延迟交换机
    public static final String DELAYED_MESSAGE = "x-delayed-message";

    //定制延迟交换机的类型
    public static final String DELAYED_TYPE = "x-delayed-type";

    @Bean
    public CustomExchange orderExchange() {
        Map<String, Object> param = new HashMap<>();
        param.put(DELAYED_TYPE, "direct");
        return new CustomExchange(EXCHANGE, DELAYED_MESSAGE, true, false, param);
    }

    @Bean
    public Queue orderQueue() {
        return new Queue(QUEUE);
    }

    @Bean
    public Binding orderBinding(Queue orderQueue, CustomExchange orderExchange) {
        return BindingBuilder.bind(orderQueue).to(orderExchange).with(KEY).noargs();
    }


}
