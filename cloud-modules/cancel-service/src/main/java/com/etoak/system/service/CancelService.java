package com.etoak.system.service;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.etoak.common.core.enums.OrderStateEnum;
import com.etoak.entity.Order;
import com.etoak.system.mapper.OrderMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CancelService {

    @Autowired
    OrderMapper orderMapper;

    @RabbitListener(queues = "order")
    public void cancel(Message message) {
        String orderNo = new String(message.getBody());
        log.info("收到消息:{}", orderNo);

        QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("order_no", orderNo);
        Order order = orderMapper.selectOne(queryWrapper);
        if (ObjectUtils.isNotEmpty(order) && order.getOrderState().equals(OrderStateEnum.NEW.getValue())) {
            order.setOrderState(OrderStateEnum.CANCEL.getValue());
            order.setCancelTime(DateUtil.now());
            order.setCancelReason("超时未支付，自动取消");

            orderMapper.updateById(order);
        }

    }
}
