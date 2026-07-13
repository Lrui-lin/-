package org.competition.module.auth.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.competition.module.auth.entity.LoginUser;

@Mapper
public interface AuthMapper {

    @Select("""
            select
              u.id as user_id,
              u.username,
              u.real_name,
              u.password_hash,
              u.enabled,
              r.code as role_code,
              r.name as role_name,
              d.id as department_id,
              d.name as department_name
            from users u
            join roles r on u.role_id = r.id
            join departments d on u.department_id = d.id
            where u.username = #{username}
            """)
    LoginUser findByUsername(String username);

}