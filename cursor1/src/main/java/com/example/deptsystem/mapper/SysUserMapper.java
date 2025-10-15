package com.example.deptsystem.mapper;

import com.example.deptsystem.domain.SysUser;
import com.example.deptsystem.dto.UserListItemVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysUserMapper {

    List<UserListItemVO> selectByConditions(
            @Param("username") String username,
            @Param("realName") String realName,
            @Param("roleId") Integer roleId,
            @Param("isActive") Integer isActive);

    int insert(SysUser user);

    int updateSelective(SysUser user);

    int deleteById(@Param("id") Integer id);

    SysUser findByUsername(@Param("username") String username);

    SysUser findById(@Param("id") Integer id);
}


