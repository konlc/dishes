package com.etoak.system.service;

import com.etoak.dto.LoginDTO;
import com.etoak.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.etoak.vo.TokenVO;
import jakarta.validation.Valid;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author etoak
 * @since 2026-03-04
 */
public interface UserService extends IService<User> {

    TokenVO login(LoginDTO loginDTO);
}
