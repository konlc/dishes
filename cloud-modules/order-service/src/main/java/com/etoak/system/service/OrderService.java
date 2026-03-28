package com.etoak.system.service;

import com.etoak.dto.OrderDTO;
import com.etoak.entity.Order;
import com.baomidou.mybatisplus.extension.service.IService;
import com.etoak.vo.OrderDetailVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author etoak
 * @since 2026-03-05
 */
public interface OrderService extends IService<Order> {

    void create(@Valid OrderDTO orderDTO);

    List<OrderDetailVO> getDetail(String orderNo);

    List<Order> getOrderList();

}
