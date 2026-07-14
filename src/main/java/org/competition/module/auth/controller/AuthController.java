package org.competition.module.auth.controller;

import jakarta.validation.Valid;
import org.competition.common.ApiResponse;
import org.competition.module.auth.dto.LoginRequest;
import org.competition.module.auth.service.AuthService;
import org.competition.module.auth.vo.LoginResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody @Valid LoginRequest loginRequest) {
        LoginResponse response = authService.login(loginRequest);
        return ApiResponse.ok(response);
    }

    @GetMapping("/me")
    public ApiResponse<LoginResponse> currentUser(
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {
        return ApiResponse.ok(authService.currentUser(authorization));
    }
}
