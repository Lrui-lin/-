package org.competition.module.project.vo;

import java.time.LocalDateTime;

public record ProjectResponse(
        Long id,
        String title,
        Long competitionId,
        String competitionName,
        String advisorName,
        String teamMembers,
        String description,
        String status,
        LocalDateTime createdAt
) {
}