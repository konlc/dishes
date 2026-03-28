package com.etoak.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 登录接口参数
 * */

@Data
public class LoginDTO {

    @NotBlank(message = "username必填")
    private String username;

    @NotBlank(message = "password必填")
    private String password;

    @NotBlank(message = "uuid必填")
    private String uuid;

    @NotBlank(message = "code必填")
    private String code;

}
