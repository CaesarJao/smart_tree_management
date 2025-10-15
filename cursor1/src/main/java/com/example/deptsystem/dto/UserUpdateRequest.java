package com.example.deptsystem.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserUpdateRequest {
    @NotNull
    private Integer userId;

    @NotBlank
    @Size(max = 50)
    private String realName;

    @Size(max = 20)
    private String phone;

    @NotNull
    private Integer roleId;

    @NotNull
    @Min(0)
    @Max(1)
    private Integer isActive;
}


