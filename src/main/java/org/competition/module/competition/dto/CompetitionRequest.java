package org.competition.module.competition.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CompetitionRequest {

    @NotBlank(message = "竞赛名称不能为空")
    private String name;

    @NotBlank(message = "主办方不能为空")
    private String organizer;

    @NotBlank(message = "竞赛级别不能为空")
    private String level;

    private String description;

    private LocalDate registrationDeadline;

    @NotNull(message = "请指定竞赛是否启用")
    private Boolean enabled;
}