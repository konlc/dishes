package com.etoak.common.core.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultVO<T> {

    public static final int SUCCESS_CODE = 200;

    public static final String SUCCESS_MESSAGE = "success！";

    public static final int DEFAULT_FAILED_CODE = 500;

    public static final String DEFAULT_FAILED_MESSAGE = "系统异常！";

    public static final int FORBIDDEN_CODE = 403;

    private Integer code;

    private String message;

    private T data;

    /**
     * 添加、更新、删除接口
     */
    public  static <T> ResultVO<T> success() {
        return success(null);
    }

    /**
     * 查询接口
     */
    public static <T> ResultVO<T> success(T data) {
        return new ResultVO<>(SUCCESS_CODE, SUCCESS_MESSAGE, data);
    }

    public static <T> ResultVO<T> failed() {
        return failed(DEFAULT_FAILED_MESSAGE);
    }

    public static <T> ResultVO<T> failed(String message) {
        return failed(DEFAULT_FAILED_CODE, message);
    }

    public static <T> ResultVO<T> failed(int code, String message) {
        return new ResultVO<>(code, message, null);
    }
}
