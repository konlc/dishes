package com.etoak.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.etoak.common.core.vo.PageVO;
import com.etoak.entity.Ingredients;

import java.util.List;

public interface IngredientsService extends IService<Ingredients> {

    // 添加食材
    void add(Ingredients ingredients);

    // 查询食材列表
    List<Ingredients> getList(Ingredients ingredients);

    // 分页接口
    PageVO<Ingredients> listPage(int pageNUm, int pageSize,Ingredients ingredients);

    // 更新接口
    void update(int id,Ingredients ingredients);

    void delete(int id);
}
