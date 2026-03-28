package com.etoak.system.service.impl;

import cn.hutool.crypto.digest.MD5;
import com.etoak.common.core.common.CommonConstant;
import com.etoak.common.core.exception.ParamException;
import com.etoak.common.jwt.JwtUtil;
import com.etoak.common.redis.RedisService;
import com.etoak.dto.LoginDTO;
import com.etoak.entity.User;
import com.etoak.system.mapper.UserMapper;
import com.etoak.system.service.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.etoak.vo.TokenVO;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author etoak
 * @since 2026-03-04
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    RedisService redisService;

    @Override
    public TokenVO login(LoginDTO loginDTO) {
        //从redis中获取验证码
        String redisCode = redisService.get(CommonConstant.REDIS_CODE_PREFIX + loginDTO.getUuid());
        if (!StringUtils.equalsIgnoreCase(loginDTO.getCode(), redisCode)) {
            throw new ParamException("验证码错误或已过期");
        }

        String password = MD5.create().digestHex(loginDTO.getPassword());
        User user = lambdaQuery().eq(User::getUsername, loginDTO.getUsername())
                .eq(User::getPassword, password).one();

        if (ObjectUtils.isEmpty(user)) {
            throw new ParamException("用户名或密码错误");
        }

        Map<String, Object> payloadMap = new HashMap<>();
        payloadMap.put(CommonConstant.LOGIN_USER_ID, user.getId());
        payloadMap.put(CommonConstant.LOGIN_USERNAME, user.getUsername());
        String token = JwtUtil.create(payloadMap);

        return new TokenVO(user.getUsername(), token);

    }
}
