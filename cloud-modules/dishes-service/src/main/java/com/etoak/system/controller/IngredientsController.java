package com.etoak.system.controller;


import com.etoak.common.core.vo.PageVO;
import com.etoak.common.core.vo.ResultVO;
import com.etoak.entity.Ingredients;
import com.etoak.system.service.IngredientsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ingredients")
public class IngredientsController {

    @Autowired
    IngredientsService ingredientsService;

    @PostMapping
    public ResultVO<Object> add(@Valid @RequestBody Ingredients ingredients) {
        ingredientsService.add(ingredients);
        return ResultVO.success();
    }

    @GetMapping("/list")
    public ResultVO<PageVO<Ingredients>> list(@RequestParam(required = false,defaultValue = "1") int pageNum,
                                      @RequestParam(required = false,defaultValue = "1") int pageSize,
                                      Ingredients ingredients) {
        PageVO<Ingredients> pageVO = ingredientsService.listPage(pageNum, pageSize, ingredients);
        return ResultVO.success(pageVO);
    }

    @PutMapping("/{id}")
    public ResultVO<Object> update(@PathVariable int id, @RequestBody Ingredients ingredients) {
        ingredientsService.update(id, ingredients);
        return ResultVO.success();
    }

    @DeleteMapping("/{id}")
    public ResultVO<Object> delete(@PathVariable int id) {
        ingredientsService.delete(id);
        return ResultVO.success();
    }

    @GetMapping("/listByType")
    public ResultVO<Object> listByType(@RequestParam String type) {
        Ingredients ingredients = new Ingredients();
        ingredients.setType(type);
        List<Ingredients> ingredientsList = ingredientsService.getList(ingredients);
        return ResultVO.success(ingredientsList);
    }

}
