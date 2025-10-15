package com.example.deptsystem.service.impl;

import com.example.deptsystem.domain.SysUser;
import com.example.deptsystem.dto.PageResponse;
import com.example.deptsystem.dto.UserCreateRequest;
import com.example.deptsystem.dto.UserListItemVO;
import com.example.deptsystem.dto.UserQueryRequest;
import com.example.deptsystem.dto.UserUpdateRequest;
import com.example.deptsystem.mapper.SysUserMapper;
import com.example.deptsystem.service.UserService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final SysUserMapper sysUserMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public PageResponse<UserListItemVO> list(UserQueryRequest req) {
        Page<Object> page = PageHelper.startPage(req.getPage(), req.getSize());
        List<UserListItemVO> list = sysUserMapper.selectByConditions(req.getUsername(), req.getRealName(), req.getRoleId(), req.getIsActive());
        return new PageResponse<>(page.getTotal(), list, req.getPage(), req.getSize(), page.getPages());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer create(UserCreateRequest req) {
        SysUser exists = sysUserMapper.findByUsername(req.getUsername());
        if (exists != null) {
            throw new DuplicateKeyException("用户名已存在");
        }
        SysUser u = new SysUser();
        u.setUsername(req.getUsername());
        u.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        u.setRealName(req.getRealName());
        u.setPhone(req.getPhone());
        u.setRoleId(req.getRoleId());
        u.setIsActive(1);
        sysUserMapper.insert(u);
        return u.getUserId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(UserUpdateRequest req) {
        SysUser u = new SysUser();
        u.setUserId(req.getUserId());
        u.setRealName(req.getRealName());
        u.setPhone(req.getPhone());
        u.setRoleId(req.getRoleId());
        u.setIsActive(req.getIsActive());
        return sysUserMapper.updateSelective(u) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean delete(Integer id) {
        return sysUserMapper.deleteById(id) > 0;
    }
}


