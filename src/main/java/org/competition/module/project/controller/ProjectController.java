package org.competition.module.project.controller;

import jakarta.validation.Valid;
import org.competition.common.ApiResponse;
import org.competition.module.auth.entity.LoginUser;
import org.competition.module.auth.service.LoginSessionService;
import org.competition.module.project.dto.ProjectCreateRequest;
import org.competition.module.project.service.ProjectService;
import org.competition.module.project.vo.ProjectResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final LoginSessionService loginSessionService;

    public ProjectController(
            ProjectService projectService,
            LoginSessionService loginSessionService
    ) {
        this.projectService = projectService;
        this.loginSessionService = loginSessionService;
    }

    @PostMapping
    public ApiResponse<ProjectResponse> create(
            @RequestBody @Valid ProjectCreateRequest request,
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {
        LoginUser loginUser = loginSessionService.requireUser(authorization);
        return ApiResponse.ok(projectService.create(request, loginUser));
    }

    @GetMapping("/mine")
    public ApiResponse<List<ProjectResponse>> mine(
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {
        LoginUser loginUser = loginSessionService.requireUser(authorization);
        return ApiResponse.ok(projectService.mine(loginUser));
    }
}