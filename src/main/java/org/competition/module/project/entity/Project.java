package org.competition.module.project.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Project {

    private Long id;
    private String title;
    private Long competitionId;
    private String competitionName;
    private Long studentId;
    private Long departmentId;
    private String advisorName;
    private String teamMembers;
    private String description;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}