package org.competition.module.competition.service;

import org.competition.module.auth.entity.LoginUser;
import org.competition.module.competition.dto.CompetitionRequest;
import org.competition.module.competition.vo.CompetitionResponse;

import java.util.List;

public interface CompetitionService {
    List<CompetitionResponse> list();

    CompetitionResponse detail(Long id);

    CompetitionResponse create(CompetitionRequest request, LoginUser loginUser);

    CompetitionResponse update(Long id, CompetitionRequest request, LoginUser loginUser);

    void delete(Long id, LoginUser loginUser);
}