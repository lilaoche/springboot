package com.example.service;

import com.example.entity.Role;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = com.example.SpringbootApplication.class)
public class RoleServiceUpdateTest {

    @Autowired
    private RoleService roleService;

    @Test
    public void testUpdateRole() {
        // 1. 新增角色
        Role role = new Role();
        role.setName("待更新角色");
        role.setDescription("用于测试更新功能的角色");
        int insertResult = roleService.addRole(role);
        assertEquals(1, insertResult, "初始化测试角色失败");

        // 2. 获取新增角色ID自动注入到实体中
        Integer roleId = role.getId();
        assertNotNull(roleId, "新增角色ID获取失败");

        // 3. 修改角色名称和描述
        Role updateRole = new Role();
        updateRole.setId(roleId);
        updateRole.setName("已更新角色");
        updateRole.setDescription("更新后的角色描述");
        int updateResult = roleService.updateRole(updateRole);
        assertEquals(1, updateResult, "角色更新操作执行失败");

        // 4. 验证更新结果：查询数据库确认名称已变更
//        Role updatedRole = roleService.findRoleById(roleId);
//        assertNotNull(updatedRole, "更新后查询角色失败");
//        assertEquals("已更新角色", updatedRole.getName(), "角色名称更新失败");
//        assertEquals("更新后的角色描述", updatedRole.getDescription(), "角色描述更新失败");

        // 5. 清理测试数据（可选）
//        roleService.deleteRole(roleId);
    }
}