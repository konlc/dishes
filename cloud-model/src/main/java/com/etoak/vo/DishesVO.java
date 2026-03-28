package com.etoak.vo;

import com.etoak.entity.Dishes;
import lombok.Data;

@Data
public class DishesVO extends Dishes {

    //主要食材
    private String mainName;

    // 辅助食材
    private String minorName;

    // 调料名称
    private String seasoningName;
}
