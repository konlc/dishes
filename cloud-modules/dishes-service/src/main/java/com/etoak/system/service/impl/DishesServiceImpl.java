package com.etoak.system.service.impl;

import cn.hutool.core.date.DateUtil;
import com.etoak.common.core.exception.ParamException;
import com.etoak.entity.Dishes;
import com.etoak.system.mapper.DishesMapper;
import com.etoak.system.service.DishesService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.etoak.vo.DishesVO;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author etoak
 * @since 2026-03-03
 */
@Service
public class DishesServiceImpl extends ServiceImpl<DishesMapper, Dishes> implements DishesService {

    @Override
    public void add(Dishes dishes) {
        if(ObjectUtils.isNotEmpty(getByName(dishes.getName()))) {
            throw new ParamException("菜品名称不能重复");
        }

        this.save(dishes);
    }

    @Override
    public void update(int id, Dishes dishes) {
        if (ObjectUtils.isEmpty(getById(id))) {
            throw new ParamException("菜品不存在");
        }

        String name = dishes.getName();
        if (StringUtils.isNotBlank(name)) {
            Dishes byName = getByName(name);
            if (ObjectUtils.isNotEmpty(byName) && !byName.getId().equals(id)) {
                throw new ParamException("不能修改为其他菜品名称");
            }
        }

        dishes.setId(id);
        this.updateById(dishes);
    }

    @Override
    public List<DishesVO> getList(Dishes dishes) {
        return baseMapper.getList(dishes);
    }

    @Override
    public void delete(int id) {
        if (ObjectUtils.isEmpty(getById(id))) {
            throw new ParamException("该菜品不存在");
        }

        this.removeById(id);
    }

    @Override
    public List<DishesVO> getByIds(List<Integer> ids) {
        return baseMapper.getByIds(ids);
    }

    // 根据菜品名称查询菜品信息
    private Dishes getByName(String name) {
        return lambdaQuery().eq(Dishes::getName, name).one();
    }
}
