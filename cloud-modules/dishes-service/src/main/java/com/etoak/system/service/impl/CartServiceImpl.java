package com.etoak.system.service.impl;

import com.etoak.common.core.common.CommonConstant;
import com.etoak.common.redis.RedisService;
import com.etoak.context.LoginUserContext;
import com.etoak.entity.Cart;
import com.etoak.entity.Dishes;
import com.etoak.system.service.CartService;
import com.etoak.system.service.DishesService;
import org.apache.commons.collections4.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    RedisService redisService;

    @Autowired
    DishesService dishesService;

    private String getCartKey() {
        return CommonConstant.CART_REDIS_PREFIX + LoginUserContext.getUserId();
    }

    @Override
    public void saveOrUpdate(Cart cart) {
        redisService.hset(getCartKey(), cart.getDishesId().toString(), cart.getDishesNum().toString());
    }

    @Override
    public List<Cart> list() {
        // {"3"="1","2"="1","4"="3"}
        Map<String, String> cartMap = redisService.hgetAll(getCartKey());

        List<Cart> cartList = new ArrayList<>();

        if (MapUtils.isNotEmpty(cartMap)) {
            // 菜品ID列表
            List<Integer> idList = cartMap.keySet().stream().map(Integer::parseInt).toList();

            // 菜品列表
            List<Dishes> dishesList = dishesService.listByIds(idList);
            cartList = dishesList.stream().map(dishes -> {
                Cart cart = new Cart();
                cart.setDishesId(dishes.getId());
                cart.setDishesNum(Integer.parseInt(cartMap.get(dishes.getId().toString())));
                cart.setDishesName(dishes.getName());
                return cart;
            }).toList();
        }

        return cartList;

    }

    @Override
    public void delete(List<String> ids) {
        redisService.hdel(getCartKey(), ids.toArray(new String[]{}));
    }
}
