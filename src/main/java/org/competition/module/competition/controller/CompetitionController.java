package org.competition.module.competition.controller;

import jakarta.validation.Valid;
import org.competition.common.ApiResponse;
import org.competition.module.auth.entity.LoginUser;
import org.competition.module.auth.service.LoginSessionService;
import org.competition.module.competition.dto.CompetitionRequest;
import org.competition.module.competition.service.CompetitionService;
import org.competition.module.competition.vo.CompetitionResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/competitions")
public class CompetitionController {

    private final CompetitionService competitionService;
    private final LoginSessionService loginSessionService;

    public CompetitionController(
            CompetitionService competitionService,
            LoginSessionService loginSessionService
    ) {
        this.competitionService = competitionService;
        this.loginSessionService = loginSessionService;
    }

    @GetMapping
    public ApiResponse<List<CompetitionResponse>> list(
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {
        loginSessionService.requireUser(authorization);
        return ApiResponse.ok(competitionService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<CompetitionResponse> detail(
            @PathVariable Long id,
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {
        loginSessionService.requireUser(authorization);
        return ApiResponse.ok(competitionService.detail(id));
    }

    @PostMapping
    public ApiResponse<CompetitionResponse> create(
            @RequestBody @Valid CompetitionRequest request,
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {
        LoginUser loginUser = loginSessionService.requireUser(authorization);
        return ApiResponse.ok(competitionService.create(request, loginUser));
    }

    @PutMapping("/{id}")
    public ApiResponse<CompetitionResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid CompetitionRequest request,
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {
        LoginUser loginUser = loginSessionService.requireUser(authorization);
        return ApiResponse.ok(competitionService.update(id, request, loginUser));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(
            @PathVariable Long id,
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {
        LoginUser loginUser = loginSessionService.requireUser(authorization);
        competitionService.delete(id, loginUser);
        return ApiResponse.ok(null);
    }
}