package com.example.dao;

import com.example.entity.Params;
import com.example.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Mapper
public interface RoleDao extends BaseMapper<Role> {
    // 新增 findAll 方法
    List<Role> findAll();
    // 新增角色
    int insertRole(Role role);

    // 更新角色
    int updateRole(Role role);

    // 删除角色
    int deleteRole(Integer id);
    // 批量删除
    int deleteBatch(@Param("ids") List<Integer> ids);
    // 新增 findBySearch 方法
    List<Role> findBySearch(@Param("params") Params params);
    List<Role> findByIds(@Param("ids") List<Integer> ids);
}