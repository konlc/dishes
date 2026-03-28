package com.etoak.system.mapper;

import com.etoak.entity.Dishes;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.etoak.vo.DishesVO;

import java.util.List;

/**
 *  DishesMapper
 *
 * @author etoak
 * @since 2026-03-03
 */
public interface DishesMapper extends BaseMapper<Dishes> {


    List<DishesVO> getList(Dishes dishes);


    List<DishesVO> getByIds(List<Integer> ids);
}
