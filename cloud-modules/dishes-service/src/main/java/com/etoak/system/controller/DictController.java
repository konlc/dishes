package com.etoak.system.controller;

import com.etoak.common.core.vo.ResultVO;
import com.etoak.entity.Dict;
import com.etoak.system.service.DictService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dict")
public class DictController {

    @Autowired
    DictService dictService;

    //查询
    @GetMapping("/list")
    public ResultVO<List<Dict>> list(@RequestParam String type) {
        List<Dict> dictList = dictService.getDictList(type);
        return ResultVO.success(dictList);
    }



}
