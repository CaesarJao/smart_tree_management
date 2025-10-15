package com.example.deptsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DictUpdateRequest {
    @NotNull(message = "字典ID不能为空")
    private Integer dictId;
    
    @NotBlank(message = "字典类型不能为空")
    private String dictType;
    
    @NotBlank(message = "字典编码不能为空")
    private String dictCode;
    
    @NotBlank(message = "字典值不能为空")
    private String dictValue;
    
    @NotNull(message = "排序不能为空")
    private Integer sortOrder;
}
