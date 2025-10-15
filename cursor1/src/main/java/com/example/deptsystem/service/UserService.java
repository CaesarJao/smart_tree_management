package com.example.deptsystem.service;

import com.example.deptsystem.dto.PageResponse;
import com.example.deptsystem.dto.UserCreateRequest;
import com.example.deptsystem.dto.UserListItemVO;
import com.example.deptsystem.dto.UserQueryRequest;
import com.example.deptsystem.dto.UserUpdateRequest;

public interface UserService {
    PageResponse<UserListItemVO> list(UserQueryRequest req);

    Integer create(UserCreateRequest req);

    Boolean update(UserUpdateRequest req);

    Boolean delete(Integer id);
}


