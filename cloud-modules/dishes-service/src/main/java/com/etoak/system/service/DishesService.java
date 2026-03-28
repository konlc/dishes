package com.etoak.system.service;

import com.etoak.entity.Dishes;
import com.baomidou.mybatisplus.extension.service.IService;
import com.etoak.vo.DishesVO;

import java.util.List;

/**
 * DishesService
 *
 * @author etoak
 * @since 2026-03-03
 */
public interface DishesService extends IService<Dishes> {

    //添加菜品
    void add(Dishes dishes);

    //更新
    void update(int id, Dishes dishes);


    List<DishesVO> getList(Dishes dishes);

    void delete(int id);

    List<DishesVO> getByIds(List<Integer> ids);
}
