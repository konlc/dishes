package com.etoak.context;

import com.etoak.common.core.common.CommonConstant;
import com.etoak.common.jwt.JwtUtil;
import com.etoak.util.ServletUtil;
import org.springframework.http.HttpHeaders;

import java.util.Map;

public class LoginUserContext {

    public static String getUserId() {
        String token = ServletUtil.getRequest().getHeader(HttpHeaders.AUTHORIZATION);
        Map<String, Object> claims = JwtUtil.parse(token);

        return claims.get(CommonConstant.LOGIN_USER_ID).toString();
    }
}
