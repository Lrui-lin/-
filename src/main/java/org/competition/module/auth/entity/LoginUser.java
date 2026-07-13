package org.competition.module.auth.entity;

import lombok.Data;

@Data
public class LoginUser {
    private Long userId;
    private String username;
    private String realName;
    private String passwordHash;
    private Boolean enabled;
    private String roleCode;
    private String roleName;
    private Long departmentId;
    private String departmentName;

}
