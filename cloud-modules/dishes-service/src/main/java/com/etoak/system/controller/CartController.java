package com.etoak.system.controller;

import com.etoak.common.core.vo.ResultVO;
import com.etoak.entity.Cart;
import com.etoak.system.service.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    CartService cartService;

    // 添加、修改购物车
    @PostMapping
    public ResultVO<Object> saveOrUpdate(@Valid @RequestBody Cart cart) {
        cartService.saveOrUpdate(cart);
        return ResultVO.success();
    }

    @GetMapping("/list")
    public ResultVO<List<Cart>> list() {
        List<Cart> cartList = cartService.list();
        return ResultVO.success(cartList);
    }

    @DeleteMapping("/{ids}")
    public ResultVO<Object> delete(@PathVariable("ids") List<String> ids) {
        cartService.delete(ids);
        return ResultVO.success();
    }


}
