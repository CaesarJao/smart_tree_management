package com.example.deptsystem.controller;

import com.example.deptsystem.dto.*;
import com.example.deptsystem.service.DictService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/system/dicts")
@RequiredArgsConstructor
public class DictController {

    private final DictService dictService;

    /**
     * 查询字典列表（分页）
     */
    @GetMapping
    public Result<PageResponse<DictListItemVO>> list(
            @RequestParam(name = "dictType", required = false) String dictType,
            @RequestParam(name = "dictCode", required = false) String dictCode,
            @RequestParam(name = "dictValue", required = false) String dictValue,
            @RequestParam(name = "page", defaultValue = "1") Integer page,
            @RequestParam(name = "size", defaultValue = "10") Integer size) {
        
        DictQueryRequest request = new DictQueryRequest();
        request.setDictType(dictType);
        request.setDictCode(dictCode);
        request.setDictValue(dictValue);
        request.setPage(page);
        request.setSize(size);
        
        return Result.success(dictService.list(request));
    }

    /**
     * 根据ID查询字典详情
     */
    @GetMapping("/{id}")
    public Result<DictListItemVO> getById(@PathVariable Integer id) {
        return Result.success(dictService.getById(id));
    }

    /**
     * 新增字典
     */
    @PostMapping
    public Result<Integer> create(@RequestBody @Valid DictCreateRequest request) {
        Integer dictId = dictService.create(request);
        return Result.success(dictId);
    }

    /**
     * 修改字典
     */
    @PutMapping
    public Result<Boolean> update(@RequestBody @Valid DictUpdateRequest request) {
        Boolean result = dictService.update(request);
        return Result.success(result);
    }

    /**
     * 删除字典
     */
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Integer id) {
        Boolean result = dictService.delete(id);
        return Result.success(result);
    }

    /**
     * 根据字典类型查询字典列表
     */
    @GetMapping("/type/{dictType}")
    public Result<List<DictListItemVO>> listByType(@PathVariable String dictType) {
        List<DictListItemVO> list = dictService.listByType(dictType);
        return Result.success(list);
    }

    /**
     * 获取所有字典类型
     */
    @GetMapping("/types")
    public Result<List<String>> getAllDictTypes() {
        List<String> types = dictService.getAllDictTypes();
        return Result.success(types);
    }
}
