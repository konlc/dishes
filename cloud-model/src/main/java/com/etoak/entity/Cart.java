package com.etoak.entity;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class Cart {

    @NotNull(message = "dishesId 不能为空")
    private Integer dishesId;

    private String dishesName;

    @NotNull(message = "dishesNum 不能为空")
    private Integer dishesNum;
}
