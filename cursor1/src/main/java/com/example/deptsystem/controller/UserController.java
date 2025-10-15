package com.example.deptsystem.controller;

import com.example.deptsystem.dto.*;
import com.example.deptsystem.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/system/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public Result<PageResponse<UserListItemVO>> list(
            @RequestParam(name = "username", required = false) String username,
            @RequestParam(name = "realName", required = false) String realName,
            @RequestParam(name = "roleId", required = false) Integer roleId,
            @RequestParam(name = "isActive", required = false) Integer isActive,
            @RequestParam(name = "page", defaultValue = "1") Integer page,
            @RequestParam(name = "size", defaultValue = "10") Integer size) {
        UserQueryRequest req = new UserQueryRequest();
        req.setUsername(username);
        req.setRealName(realName);
        req.setRoleId(roleId);
        req.setIsActive(isActive);
        req.setPage(page);
        req.setSize(size);
        return Result.success(userService.list(req));
    }

    @PostMapping
    public Result<Integer> create(@RequestBody @Valid UserCreateRequest req) {
        Integer userId = userService.create(req);
        return Result.success(userId);
    }

    @PutMapping
    public Result<Boolean> update(@RequestBody @Valid UserUpdateRequest req) {
        Boolean ok = userService.update(req);
        return Result.success(ok);
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Integer id) {
        Boolean ok = userService.delete(id);
        return Result.success(ok);
    }
}