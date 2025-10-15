package com.example.deptsystem.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DictListItemVO {
    private Integer dictId;
    private String dictType;
    private String dictCode;
    private String dictValue;
    private Integer sortOrder;
    private LocalDateTime createdAt;
}
