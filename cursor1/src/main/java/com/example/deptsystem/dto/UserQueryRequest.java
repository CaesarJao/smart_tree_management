package com.example.deptsystem.dto;

import lombok.Data;

@Data
public class UserQueryRequest {
    private String username;
    private String realName;
    private Integer roleId;
    private Integer isActive;
    private Integer page = 1;
    private Integer size = 10;
}


