package com.etoak.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Dishes
 *
 * @author etoak
 * @since 2026-03-03
 */
@Data
@TableName("t_dishes")
public class Dishes implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 菜品名称
     */
    @NotBlank(message = "name 必填")
    private String name;

    /**
     * 菜品图片
     */
    @NotBlank(message = "url 必填")
    private String url;

    /**
     * 主要食材的id
     */
    @NotNull(message = "main 必填")
    private Integer main;

    /**
     * 主要食材份量
     */
    @NotNull(message = "mainNUm 必填")
    private Integer mainNum;

    /**
     * 辅助食材的id
     */
    @NotNull(message = "minor比太难")
    private Integer minor;

    /**
     * 辅助食材份量
     */
    @NotNull(message = "minorNUm 必填")
    private Integer minorNum;

    /**
     * 配料的id
     */
    @NotNull(message = "seasoning必填")
    private Integer seasoning;

    /**
     * 配料份量
     */
    @NotNull(message = "seasoningNum 必填")
    private Integer seasoningNum;

    /**
     * 菜品描述
     */
    @NotBlank(message = "description 必填")
    private String description;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private String createTime;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.UPDATE)
    private String updateTime;
}