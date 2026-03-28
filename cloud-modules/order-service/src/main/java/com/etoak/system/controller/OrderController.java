package com.etoak.system.controller;


import com.etoak.common.core.vo.PageVO;
import com.etoak.common.core.vo.ResultVO;
import com.etoak.dto.OrderDTO;
import com.etoak.entity.Order;
import com.etoak.system.service.OrderService;
import com.etoak.util.PageUtil;
import com.etoak.vo.OrderDetailVO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author etoak
 * @since 2026-03-05
 */
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    // 创建订单
    @PostMapping
    public ResultVO<Object> create(@Valid @RequestBody OrderDTO orderDTO) {
        orderService.create(orderDTO);
        return ResultVO.success();
    }

    @GetMapping("/detail")
    public ResultVO<List<OrderDetailVO>> getDetail(@RequestParam String orderNo) {
        List<OrderDetailVO> orderDetailVOList = orderService.getDetail(orderNo);
        return ResultVO.success(orderDetailVOList);
    }

    @GetMapping("/list")
    public ResultVO<PageVO<Order>> getOrderList() {
        PageUtil.startPage();
        List<Order> orderList = orderService.getOrderList();
        PageVO<Order> pageVO = PageUtil.getPageVO(orderList);
        return ResultVO.success(pageVO);
    }
}

