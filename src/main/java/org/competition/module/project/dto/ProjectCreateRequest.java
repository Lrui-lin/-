package org.competition.module.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProjectCreateRequest {

    @NotBlank(message = "项目名称不能为空")
    private String title;

    @NotNull(message = "请选择竞赛目录")
    private Long competitionId;

    private String advisorName;

    private String teamMembers;

    private String description;
}