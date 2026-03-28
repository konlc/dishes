package com.etoak.system.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import com.alibaba.nacos.common.utils.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.etoak.common.core.enums.OrderStateEnum;
import com.etoak.common.core.vo.ResultVO;
import com.etoak.context.LoginUserContext;
import com.etoak.dto.OrderDTO;
import com.etoak.entity.Order;
import com.etoak.entity.OrderItem;
import com.etoak.system.api.DishesService;
import com.etoak.system.config.OrderQueueConfig;
import com.etoak.system.mapper.OrderMapper;
import com.etoak.system.service.OrderItemService;
import com.etoak.system.service.OrderService;
import com.etoak.vo.DishesVO;
import com.etoak.vo.OrderDetailVO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author etoak
 * @since 2026-03-05
 */
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    OrderItemService orderItemService;

    @Autowired
    RabbitTemplate rabbitTemplate;

    @Autowired
    DishesService dishesService;


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void create(OrderDTO orderDTO) {
        // 分布式ID算法 - 雪花算法
        String orderNo = IdUtil.getSnowflakeNextIdStr();

        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(Integer.parseInt(LoginUserContext.getUserId()));
        order.setOrderState(OrderStateEnum.NEW.getValue());
        order.setPrepareTime(orderDTO.getPrepareTime());
        order.setCreateTime(DateUtil.now());
        this.save(order);

        // 批量插入订单项
        orderDTO.getItemList().forEach(item -> item.setOrderNo(orderNo));
        orderItemService.saveBatch(orderDTO.getItemList());


        rabbitTemplate.convertAndSend(OrderQueueConfig.EXCHANGE,
                OrderQueueConfig.KEY,
                orderNo,
                message -> {
                    message.getMessageProperties().setDelayLong(20 * 1000L);
                    return message;
                });
    }

    @Override
    public List<OrderDetailVO> getDetail(String orderNo) {
        List<OrderDetailVO> orderDetailList = new ArrayList<>();
        List<OrderItem> orderItemList = orderItemService.lambdaQuery().eq(OrderItem::getOrderNo, orderNo).list();

        if (CollectionUtils.isNotEmpty(orderItemList)) {

            List<Integer> dishesIds = new ArrayList<>();
            Map<Integer, Integer> dishesIdMap = new HashMap<>();
            orderItemList.forEach(item -> {
                dishesIdMap.put(item.getDishesId(), item.getDishesNum());
                dishesIds.add(item.getDishesId());
            });

            ResultVO<List<DishesVO>> resultVO = dishesService.getByIds(dishesIds);
            if (resultVO.getCode().equals(ResultVO.SUCCESS_CODE) && CollectionUtils.isNotEmpty(resultVO.getData())) {
                List<DishesVO> dishesList = resultVO.getData();
                orderDetailList = dishesList.stream().map(dishes -> {
                    OrderDetailVO orderDetailVO = new OrderDetailVO();
                    orderDetailVO.setOrderNo(orderNo);
                    orderDetailVO.setDishesName(dishes.getName());
                    orderDetailVO.setDishesNum(dishesIdMap.get(dishes.getId()));

                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer
                            .append(dishes.getMainName()).append("：").append(dishes.getMainNum()).append("g").append("；")
                            .append(dishes.getMinorName()).append("：").append(dishes.getMinorNum()).append("g").append("；")
                            .append(dishes.getSeasoningName()).append("：").append(dishes.getSeasoningNum()).append("g").append("；");
                    orderDetailVO.setDetail(stringBuffer.toString());

                    return orderDetailVO;
                }).toList();
            }
        }

        return orderDetailList;
    }

    @Override
    public List<Order> getOrderList() {
        int userId = Integer.parseInt(LoginUserContext.getUserId());
        return lambdaQuery().eq(Order::getUserId, userId).list();
    }


}
