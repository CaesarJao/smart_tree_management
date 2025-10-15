package com.example.deptsystem.dto;

import lombok.Data;

@Data
public class DictQueryRequest {
    private String dictType;
    private String dictCode;
    private String dictValue;
    private Integer page = 1;
    private Integer size = 10;
}
