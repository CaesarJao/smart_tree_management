package com.example.deptsystem.domain;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SysDict {
    private Integer dictId;
    private String dictType;
    private String dictCode;
    private String dictValue;
    private Integer sortOrder;
    private LocalDateTime createdAt;
}
