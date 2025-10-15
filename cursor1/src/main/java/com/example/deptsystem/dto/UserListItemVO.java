package com.example.deptsystem.dto;

import lombok.Data;

@Data
public class UserListItemVO {
    private Integer userId;
    private String username;
    private String realName;
    private String phone;
    private String roleName;
    private Integer isActive;
    private String createTime;
}


