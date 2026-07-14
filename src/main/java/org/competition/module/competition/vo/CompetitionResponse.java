package org.competition.module.competition.vo;

import java.time.LocalDate;

public record CompetitionResponse(
        Long id,
        String name,
        String organizer,
        String level,
        String description,
        LocalDate registrationDeadline,
        Boolean enabled
) {
}