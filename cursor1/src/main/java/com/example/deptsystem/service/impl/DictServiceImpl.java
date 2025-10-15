package com.example.deptsystem.service.impl;

import com.example.deptsystem.domain.SysDict;
import com.example.deptsystem.dto.*;
import com.example.deptsystem.mapper.SysDictMapper;
import com.example.deptsystem.service.DictService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DictServiceImpl implements DictService {

    private final SysDictMapper sysDictMapper;

    @Override
    public PageResponse<DictListItemVO> list(DictQueryRequest request) {
        PageHelper.startPage(request.getPage(), request.getSize());
        List<SysDict> dicts = sysDictMapper.selectPage(request);
        PageInfo<SysDict> pageInfo = new PageInfo<>(dicts);
        
        List<DictListItemVO> voList = dicts.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return new PageResponse<>(
                pageInfo.getTotal(),
                voList,
                pageInfo.getPageNum(),
                pageInfo.getPageSize(),
                pageInfo.getPages()
        );
    }

    @Override
    public DictListItemVO getById(Integer dictId) {
        SysDict dict = sysDictMapper.selectById(dictId);
        if (dict == null) {
            throw new RuntimeException("字典不存在");
        }
        return convertToVO(dict);
    }

    @Override
    @Transactional
    public Integer create(DictCreateRequest request) {
        // 检查字典类型和编码的唯一性
        int count = sysDictMapper.countByTypeAndCode(request.getDictType(), request.getDictCode(), null);
        if (count > 0) {
            throw new RuntimeException("该字典类型下已存在相同编码的字典");
        }
        
        SysDict dict = new SysDict();
        BeanUtils.copyProperties(request, dict);
        sysDictMapper.insert(dict);
        return dict.getDictId();
    }

    @Override
    @Transactional
    public Boolean update(DictUpdateRequest request) {
        // 检查字典是否存在
        SysDict existingDict = sysDictMapper.selectById(request.getDictId());
        if (existingDict == null) {
            throw new RuntimeException("字典不存在");
        }
        
        // 检查字典类型和编码的唯一性（排除当前记录）
        int count = sysDictMapper.countByTypeAndCode(request.getDictType(), request.getDictCode(), request.getDictId());
        if (count > 0) {
            throw new RuntimeException("该字典类型下已存在相同编码的字典");
        }
        
        SysDict dict = new SysDict();
        BeanUtils.copyProperties(request, dict);
        int result = sysDictMapper.update(dict);
        return result > 0;
    }

    @Override
    @Transactional
    public Boolean delete(Integer dictId) {
        // 检查字典是否存在
        SysDict dict = sysDictMapper.selectById(dictId);
        if (dict == null) {
            throw new RuntimeException("字典不存在");
        }
        
        int result = sysDictMapper.deleteById(dictId);
        return result > 0;
    }

    @Override
    public List<DictListItemVO> listByType(String dictType) {
        List<SysDict> dicts = sysDictMapper.selectByDictType(dictType);
        return dicts.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getAllDictTypes() {
        return sysDictMapper.selectAllDictTypes();
    }

    private DictListItemVO convertToVO(SysDict dict) {
        DictListItemVO vo = new DictListItemVO();
        BeanUtils.copyProperties(dict, vo);
        return vo;
    }
}
