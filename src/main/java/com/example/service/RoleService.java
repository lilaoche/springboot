package com.example.service;

import com.example.dao.RoleDao;
import com.example.entity.Params;
import com.example.entity.Role;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class RoleService {

    @Resource
    private RoleDao roleDao;

    public PageInfo<Role> findBySearch(Params params) {
        PageHelper.startPage(params.getPageNum(), params.getPageSize());
        List<Role> list = roleDao.findBySearch(params);
        return PageInfo.of(list);
    }

    public List<Role> findAll() {
        return roleDao.findAll();
    }

    // 新增角色
    public int addRole(Role role) {
        return roleDao.insertRole(role);
    }

    // 更新角色
    public int updateRole(Role role) {
        return roleDao.updateRole(role);
    }

    // 删除角色
    public int deleteRole(Integer id) {
        return roleDao.deleteRole(id);
    }

    public int deleteBatch(List<Integer> ids) {
        return roleDao.deleteBatch(ids);
    }
    public Role findRoleById(Integer roleId) {
        return roleDao.selectByPrimaryKey(roleId);
    }
    // 新增根据ID列表查询角色的方法
    public List<Role> findByIds(List<Integer> ids) {
        return roleDao.findByIds(ids);
    }
}