package org.competition.module.auth.service.impl;

import org.competition.module.auth.dto.LoginRequest;
import org.competition.module.auth.entity.LoginUser;
import org.competition.module.auth.mapper.AuthMapper;
import org.competition.module.auth.service.AuthService;
import org.competition.module.auth.service.LoginSessionService;
import org.competition.module.auth.vo.LoginResponse;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthMapper authMapper;
    private final LoginSessionService loginSessionService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthServiceImpl(AuthMapper authMapper, LoginSessionService loginSessionService) {
        this.authMapper = authMapper;
        this.loginSessionService = loginSessionService;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        LoginUser user = authMapper.findByUsername(request.getUsername().trim());

        if (user == null) {
            throw new IllegalArgumentException("账号或密码错误");
        }

        if (!Boolean.TRUE.equals(user.getEnabled())) {
            throw new IllegalArgumentException("账号已被停用");
        }

        boolean matched = passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash()
        );

        if (!matched) {
            throw new IllegalArgumentException("账号或密码错误");
        }

        String token = loginSessionService.create(user);
        return toResponse(token, user);
    }

    @Override
    public LoginResponse currentUser(String authorization) {
        LoginUser user = loginSessionService.requireUser(authorization);
        return toResponse(null, user);
    }

    private LoginResponse toResponse(String token, LoginUser user) {
        return new LoginResponse(
                token,
                user.getUserId(),
                user.getUsername(),
                user.getRealName(),
                user.getRoleCode(),
                user.getRoleName(),
                user.getDepartmentId(),
                user.getDepartmentName()
        );
    }
}