package org.competition.module.auth.service;

import org.competition.module.auth.entity.LoginUser;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LoginSessionService {
    private final Map<String, LoginUser> sessions = new ConcurrentHashMap<>();

    public String create(LoginUser user) {
        String token = UUID.randomUUID().toString();
        sessions.put(token, user);
        return token;
    }

    public LoginUser requireUser(String authorization) {
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            throw new IllegalArgumentException("请先登录");
        }

        String token = authorization.substring(7).trim();
        LoginUser user = sessions.get(token);

        if (user == null) {
            throw new IllegalArgumentException("登录已失效，请重新登录");
        }

        return user;
    }
}
