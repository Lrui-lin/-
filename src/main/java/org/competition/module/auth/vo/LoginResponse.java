package org.competition.module.auth.vo;

public record LoginResponse(
        Long userId,
        String username,
        String realName,
        String roleCode,
        String roleName,
        Long departmentId,
        String departmentName
) {
}
