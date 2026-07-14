package org.competition.module.competition.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Competition {

    private Long id;
    private String name;
    private String organizer;
    private String level;
    private String description;
    private LocalDate registrationDeadline;
    private Boolean enabled;
    private Long createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}