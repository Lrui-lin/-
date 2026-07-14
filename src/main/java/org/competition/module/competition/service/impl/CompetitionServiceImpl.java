package org.competition.module.competition.service.impl;

import org.competition.module.auth.entity.LoginUser;
import org.competition.module.competition.dto.CompetitionRequest;
import org.competition.module.competition.entity.Competition;
import org.competition.module.competition.mapper.CompetitionMapper;
import org.competition.module.competition.vo.CompetitionResponse;
import org.competition.module.competition.service.CompetitionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompetitionServiceImpl implements CompetitionService {

    private final CompetitionMapper competitionMapper;

    public CompetitionServiceImpl(CompetitionMapper competitionMapper) {
        this.competitionMapper = competitionMapper;
    }

    public List<CompetitionResponse> list() {
        return competitionMapper.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CompetitionResponse detail(Long id) {
        Competition competition = requireCompetition(id);
        return toResponse(competition);
    }

    public CompetitionResponse create(CompetitionRequest request, LoginUser loginUser) {
        requireSchoolAdmin(loginUser);

        Competition competition = fromRequest(request);
        competition.setCreatedBy(loginUser.getUserId());

        competitionMapper.insert(competition);
        return toResponse(competition);
    }

    public CompetitionResponse update(Long id, CompetitionRequest request, LoginUser loginUser) {
        requireSchoolAdmin(loginUser);

        Competition competition = fromRequest(request);
        competition.setId(id);

        int rows = competitionMapper.update(competition);
        if (rows == 0) {
            throw new IllegalArgumentException("竞赛目录不存在");
        }

        return detail(id);
    }

    public void delete(Long id, LoginUser loginUser) {
        requireSchoolAdmin(loginUser);

        int rows = competitionMapper.deleteById(id);
        if (rows == 0) {
            throw new IllegalArgumentException("竞赛目录不存在");
        }
    }

    private Competition requireCompetition(Long id) {
        Competition competition = competitionMapper.findById(id);
        if (competition == null) {
            throw new IllegalArgumentException("竞赛目录不存在");
        }
        return competition;
    }

    private void requireSchoolAdmin(LoginUser loginUser) {
        if (!"SCHOOL_ADMIN".equals(loginUser.getRoleCode())) {
            throw new IllegalArgumentException("只有学校管理员可以管理竞赛目录");
        }
    }

    private Competition fromRequest(CompetitionRequest request) {
        Competition competition = new Competition();
        competition.setName(request.getName().trim());
        competition.setOrganizer(request.getOrganizer().trim());
        competition.setLevel(request.getLevel().trim());
        competition.setDescription(request.getDescription());
        competition.setRegistrationDeadline(request.getRegistrationDeadline());
        competition.setEnabled(request.getEnabled());
        return competition;
    }

    private CompetitionResponse toResponse(Competition competition) {
        return new CompetitionResponse(
                competition.getId(),
                competition.getName(),
                competition.getOrganizer(),
                competition.getLevel(),
                competition.getDescription(),
                competition.getRegistrationDeadline(),
                competition.getEnabled()
        );
    }
}