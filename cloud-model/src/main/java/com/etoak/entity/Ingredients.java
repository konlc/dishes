package com.etoak.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@TableName("t_ingredients")
@Data
public class Ingredients {

    @TableId(type = IdType.AUTO)
    private Integer id;

    @NotBlank(message = "name 必填")
    private String name;

    @NotBlank(message = "url 必填")
    private String url;

    @NotBlank(message = "type 必填")
    @Pattern(regexp = "\\d{1}", message = "type 只能传入一维数字")
    private String type;

    @NotBlank(message = "description 不能为空")
    private String description;


    private String createTime;

    private String updateTime;
}
