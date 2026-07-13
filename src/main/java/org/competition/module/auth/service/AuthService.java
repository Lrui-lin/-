package org.competition.module.auth.service;

import org.competition.module.auth.dto.LoginRequest;
import org.competition.module.auth.entity.LoginUser;
import org.competition.module.auth.mapper.AuthMapper;
import org.competition.module.auth.vo.LoginResponse;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthMapper authMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(AuthMapper authMapper) {
        this.authMapper = authMapper;
    }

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

        return new LoginResponse(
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