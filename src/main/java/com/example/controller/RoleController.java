package com.example.controller;

import com.example.common.Result;
import com.example.entity.Params;
import com.example.entity.Role;
import com.example.service.AdminService;
import com.example.service.RoleService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Resource
    private RoleService roleService;
    @Resource
    private AdminService adminService;

    // 查询所有角色
//    @GetMapping("/search")
//    public Result findAll() {
//        List<Role> list = roleService.findAll();
//        int total = list.size(); // 获取数据总数
//        Map<String, Object> data = new HashMap<>();
//        data.put("list", list);
//        data.put("total", total);
//        return Result.success(data);
//    }
    @GetMapping("/search")
    public Result findBySearch(Params params) {
        PageInfo<Role> info = roleService.findBySearch(params);
        Map<String, Object> data = new HashMap<>();
        data.put("list", info.getList());
        data.put("total", info.getTotal());
        return Result.success(data);
    }

    // 新增角色
    @PostMapping
    public Result addRole(@RequestBody Role role) {
        int result = roleService.addRole(role);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("新增角色失败");
        }
    }

    // 更新角色
    @PutMapping
    public Result updateRole(@RequestBody Role role) {
        int result = roleService.updateRole(role);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("更新角色失败");
        }
    }

    // 删除角色
    @DeleteMapping("/{id}")
    public Result deleteRole(@PathVariable Integer id) {
        int count = adminService.selectRoleCount(id);
        if(count>0){
            return Result.error("该角色已被关联，无法删除");
        }
        int result = roleService.deleteRole(id);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("删除角色失败");
        }
    }
}