package com.etoak.system.controller;


import com.etoak.common.core.vo.PageVO;
import com.etoak.common.core.vo.ResultVO;
import com.etoak.entity.Dishes;
import com.etoak.system.service.DishesService;
import com.etoak.util.PageUtil;
import com.etoak.vo.DishesVO;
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
 * @since 2026-03-03
 */
@RestController
@RequestMapping("/dishes")
public class DishesController {

    @Autowired
    DishesService dishesService;

    @PostMapping
    public ResultVO<Object> add(@Valid @RequestBody Dishes dishes) {
        dishesService.add(dishes);
        return ResultVO.success();
    }

    @PutMapping("/{id}")
    public ResultVO<Object> update(@PathVariable int id, @RequestBody Dishes dishes) {
        dishesService.update(id , dishes);
        return ResultVO.success();
    }

    // 分页查询
    @GetMapping("/list")
    public ResultVO<PageVO<DishesVO>> list(Dishes dishes) {
        PageUtil.startPage();
        List<DishesVO> dishesVOList = dishesService.getList(dishes);
        PageVO<DishesVO> pageVO = PageUtil.getPageVO(dishesVOList);
        return ResultVO.success(pageVO);
    }

    @DeleteMapping("/{id}")
    public ResultVO<Object> delete(@PathVariable int id) {
        dishesService.delete(id);
        return ResultVO.success();
    }

    @GetMapping("/{ids}")
    public ResultVO<List<DishesVO>> getByIds(@PathVariable List<Integer> ids) {
        List<DishesVO> dishesVOList = dishesService.getByIds(ids);
        return ResultVO.success(dishesVOList);
    }

}

