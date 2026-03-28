package com.etoak.system.service.impl;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.etoak.common.core.exception.ParamException;
import com.etoak.common.core.vo.PageVO;
import com.etoak.entity.Ingredients;
import com.etoak.system.mapper.IngredientsMapper;
import com.etoak.system.service.IngredientsService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.micrometer.common.util.StringUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredientsServiceImpl extends ServiceImpl<IngredientsMapper, Ingredients> implements IngredientsService {
    @Override
    public void add(Ingredients ingredients) {
        if (ObjectUtils.isNotEmpty(getByName(ingredients.getName()))) {
            throw new ParamException("食材名字重复");
        }
        ingredients.setCreateTime(DateUtil.now());
        this.save(ingredients);
    }

    @Override
    public List<Ingredients> getList(Ingredients ingredients) {
        return lambdaQuery()
                .likeRight(StringUtils.isNotBlank(ingredients.getName()),Ingredients::getName,ingredients.getName())
                .eq(StringUtils.isNotBlank(ingredients.getType()),Ingredients::getType,ingredients.getType())
                .list();
    }

    @Override
    public PageVO<Ingredients> listPage(int pageNUm, int pageSize, Ingredients ingredients) {
        PageHelper.startPage(pageNUm, pageSize);
        List<Ingredients> ingredientsList = getList(ingredients);
        PageInfo<Ingredients> pageInfo = new PageInfo<>(ingredientsList);
        return new PageVO<>(pageInfo.getTotal(), ingredientsList);
    }

    @Override
    public void update(int id, Ingredients ingredients) {
        if (ObjectUtils.isEmpty(getById(id))) {
            throw new ParamException("食材不存在");
        }

        String ingredientsName = ingredients.getName();
        if (StringUtils.isNotBlank(ingredientsName)) {
            Ingredients byName = getByName(ingredientsName);
            if (ObjectUtils.isNotEmpty(byName) && !byName.getId().equals(id)) {
                throw new ParamException("食材名称不能和其他食材名称一致");
            }
        }

        ingredients.setId(id);
        ingredients.setUpdateTime(DateUtil.now());
        this.updateById(ingredients);
    }

    @Override
    public void delete(int id) {
        if (ObjectUtils.isEmpty(getById(id))) {
            throw new ParamException("该食材不存在");
        }

        this.removeById(id);
    }


    private Ingredients getByName(String name) {
        return lambdaQuery().eq(Ingredients::getName,name).one();
    }
}
