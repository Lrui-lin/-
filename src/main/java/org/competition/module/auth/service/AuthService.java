package org.competition.module.auth.service;

import org.competition.module.auth.dto.LoginRequest;
import org.competition.module.auth.vo.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    LoginResponse currentUser(String authorization);
}