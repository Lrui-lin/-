package org.competition.module.project.mapper;

import org.apache.ibatis.annotations.*;
import org.competition.module.project.entity.Project;

import java.util.List;

@Mapper
public interface ProjectMapper {

    @Select("""
            select id, enabled
            from competitions
            where id = #{id}
            """)
    CompetitionState findCompetitionState(Long id);

    @Insert("""
            insert into projects(
              title,
              competition_id,
              student_id,
              department_id,
              advisor_name,
              team_members,
              description,
              status
            )
            values(
              #{title},
              #{competitionId},
              #{studentId},
              #{departmentId},
              #{advisorName},
              #{teamMembers},
              #{description},
              #{status}
            )
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Project project);

    @Select("""
            select
              p.*,
              c.name as competition_name
            from projects p
            join competitions c on c.id = p.competition_id
            where p.student_id = #{studentId}
            order by p.created_at desc, p.id desc
            """)
    List<Project> findByStudentId(Long studentId);

    record CompetitionState(
            Long id,
            Boolean enabled
    ) {
    }
}