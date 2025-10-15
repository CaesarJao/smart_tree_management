package com.example.deptsystem.service;

import com.example.deptsystem.dto.*;
import java.util.List;

public interface DictService {
    
    /**
     * 分页查询字典列表
     */
    PageResponse<DictListItemVO> list(DictQueryRequest request);
    
    /**
     * 根据ID查询字典详情
     */
    DictListItemVO getById(Integer dictId);
    
    /**
     * 新增字典
     */
    Integer create(DictCreateRequest request);
    
    /**
     * 更新字典
     */
    Boolean update(DictUpdateRequest request);
    
    /**
     * 删除字典
     */
    Boolean delete(Integer dictId);
    
    /**
     * 根据字典类型查询字典列表
     */
    List<DictListItemVO> listByType(String dictType);
    
    /**
     * 获取所有字典类型
     */
    List<String> getAllDictTypes();
}
