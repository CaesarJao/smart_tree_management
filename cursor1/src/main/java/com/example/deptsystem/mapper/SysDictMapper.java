package com.example.deptsystem.mapper;

import com.example.deptsystem.domain.SysDict;
import com.example.deptsystem.dto.DictQueryRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysDictMapper {
    
    /**
     * 分页查询字典列表
     */
    List<SysDict> selectPage(DictQueryRequest request);
    
    /**
     * 根据ID查询字典详情
     */
    SysDict selectById(@Param("dictId") Integer dictId);
    
    /**
     * 新增字典
     */
    int insert(SysDict dict);
    
    /**
     * 更新字典
     */
    int update(SysDict dict);
    
    /**
     * 删除字典
     */
    int deleteById(@Param("dictId") Integer dictId);
    
    /**
     * 根据字典类型查询字典列表
     */
    List<SysDict> selectByDictType(@Param("dictType") String dictType);
    
    /**
     * 获取所有字典类型
     */
    List<String> selectAllDictTypes();
    
    /**
     * 检查字典类型和编码的唯一性
     */
    int countByTypeAndCode(@Param("dictType") String dictType, @Param("dictCode") String dictCode, @Param("excludeId") Integer excludeId);
}
