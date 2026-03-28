package com.etoak.system.service;

import com.etoak.entity.Cart;

import java.util.List;

public interface CartService {

    // 新增或修改购物车
    void saveOrUpdate(Cart cart);

    // 查询购物车列表
    List<Cart> list();

    // 删除购物车中的菜品
    void delete(List<String> ids);
}
