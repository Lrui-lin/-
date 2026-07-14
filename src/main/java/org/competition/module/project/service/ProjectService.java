// end/src/main/java/org/competition/module/project/service/ProjectService.java
package org.competition.module.project.service;

import org.competition.module.auth.entity.LoginUser;
import org.competition.module.project.dto.ProjectCreateRequest;
import org.competition.module.project.vo.ProjectResponse;

import java.util.List;

public interface ProjectService {

    ProjectResponse create(ProjectCreateRequest request, LoginUser loginUser);

    List<ProjectResponse> mine(LoginUser loginUser);
}