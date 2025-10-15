package com.example.deptsystem.domain;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SysUser {
    private Integer userId;
    private String username;
    private String passwordHash;
    private String realName;
    private String phone;
    private Integer roleId;
    private Integer isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}


