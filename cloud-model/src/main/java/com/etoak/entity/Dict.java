package com.etoak.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("t_dict")
public class Dict {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String type;

    private String label;// 名称 男 女

    private String value;// 值 1|0

    private Integer sort;// 排序
}
