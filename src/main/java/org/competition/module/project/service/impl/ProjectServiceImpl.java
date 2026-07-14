// end/src/main/java/org/competition/module/project/service/impl/ProjectServiceImpl.java
package org.competition.module.project.service.impl;

import org.competition.module.auth.entity.LoginUser;
import org.competition.module.project.dto.ProjectCreateRequest;
import org.competition.module.project.entity.Project;
import org.competition.module.project.mapper.ProjectMapper;
import org.competition.module.project.service.ProjectService;
import org.competition.module.project.vo.ProjectResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectMapper projectMapper;

    public ProjectServiceImpl(ProjectMapper projectMapper) {
        this.projectMapper = projectMapper;
    }

    @Override
    public ProjectResponse create(ProjectCreateRequest request, LoginUser loginUser) {
        requireStudent(loginUser);

        ProjectMapper.CompetitionState competitionState =
                projectMapper.findCompetitionState(request.getCompetitionId());

        if (competitionState == null) {
            throw new IllegalArgumentException("竞赛目录不存在");
        }

        if (!Boolean.TRUE.equals(competitionState.enabled())) {
            throw new IllegalArgumentException("该竞赛目录未启用");
        }

        Project project = new Project();
        project.setTitle(request.getTitle().trim());
        project.setCompetitionId(request.getCompetitionId());
        project.setStudentId(loginUser.getUserId());
        project.setDepartmentId(loginUser.getDepartmentId());
        project.setAdvisorName(request.getAdvisorName());
        project.setTeamMembers(request.getTeamMembers());
        project.setDescription(request.getDescription());
        project.setStatus("DRAFT");

        projectMapper.insert(project);

        return toResponse(project);
    }

    @Override
    public List<ProjectResponse> mine(LoginUser loginUser) {
        requireStudent(loginUser);

        return projectMapper.findByStudentId(loginUser.getUserId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private void requireStudent(LoginUser loginUser) {
        if (!"STUDENT".equals(loginUser.getRoleCode())) {
            throw new IllegalArgumentException("只有学生可以创建和查看自己的项目");
        }
    }

    private ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getTitle(),
                project.getCompetitionId(),
                project.getCompetitionName(),
                project.getAdvisorName(),
                project.getTeamMembers(),
                project.getDescription(),
                project.getStatus(),
                project.getCreatedAt()
        );
    }
}