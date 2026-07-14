package org.competition.module.competition.mapper;

import org.apache.ibatis.annotations.*;
import org.competition.module.competition.entity.Competition;

import java.util.List;

@Mapper
public interface CompetitionMapper {

    @Select("""
            select *
            from competitions
            order by created_at desc, id desc
            """)
    List<Competition> findAll();

    @Select("""
            select *
            from competitions
            where id = #{id}
            """)
    Competition findById(Long id);

    @Insert("""
            insert into competitions(
              name,
              organizer,
              level,
              description,
              registration_deadline,
              enabled,
              created_by
            )
            values(
              #{name},
              #{organizer},
              #{level},
              #{description},
              #{registrationDeadline},
              #{enabled},
              #{createdBy}
            )
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Competition competition);

    @Update("""
            update competitions
            set
              name = #{name},
              organizer = #{organizer},
              level = #{level},
              description = #{description},
              registration_deadline = #{registrationDeadline},
              enabled = #{enabled}
            where id = #{id}
            """)
    int update(Competition competition);

    @Delete("""
            delete from competitions
            where id = #{id}
            """)
    int deleteById(Long id);
}