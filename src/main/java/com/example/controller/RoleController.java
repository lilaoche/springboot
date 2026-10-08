package com.example.controller;

import com.example.common.Result;
import com.example.entity.Params;
import com.example.entity.Role;
import com.example.service.AdminService;
import com.example.service.RoleService;
import com.example.utils.ExcelUtil;
import com.github.pagehelper.PageInfo;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
@RestController
@RequestMapping("/role")
public class RoleController {

    @Resource
    private RoleService roleService;
    @Resource
    private AdminService adminService;
    @Resource
    private RedisTemplate<String, Object> redisTemplate;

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
//    public Result addRole(@RequestBody Role role) {
//        int result = roleService.addRole(role);
//        if (result > 0) {
//            return Result.success();
//        } else {
//            return Result.error("新增角色失败");
//        }
//    }
    public Result addRole(@RequestBody Role role) {
        // 分布式锁键（可根据角色名称或唯一标识生成）
        String lockKey = "role:add:" + role.getName();
        Boolean locked = redisTemplate.opsForValue().setIfAbsent(lockKey, "1", 5, TimeUnit.SECONDS);

//        if (Boolean.FALSE.equals(locked)) {
//            return Result.error("操作太频繁，请稍后再试");
//        }

        try {
            int result = roleService.addRole(role);
            if (result > 0) {
                return Result.success();
            } else {
                return Result.error("新增角色失败");
            }
        } finally {
            // 只有持有锁的线程才能释放锁（防止误删其他线程的锁）
            String lockValue = (String) redisTemplate.opsForValue().get(lockKey);
            if ("1".equals(lockValue)) {
                redisTemplate.delete(lockKey);
            }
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

    //批量刪除
    @PutMapping("/delBatch")
    public Result delBatch(@RequestBody List<Integer> ids) {
        // 检查是否有角色被关联
        for (Integer id : ids) {
            int count = adminService.selectRoleCount(id);
            if (count > 0) {
                return Result.error("选中的角色中包含已关联的角色，无法删除");
            }
        }
        // 执行批量删除
        int result = roleService.deleteBatch(ids);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("批量删除角色失败");
        }
    }

//    导出接口
    @GetMapping("/export")
    public void exportRoles(HttpServletResponse response, Params params) throws IOException {
        List<Role> roles;
        // 如果传递了ids，则只导出勾选的角色
        if (params.getIds() != null && !params.getIds().isEmpty()) {
            roles = roleService.findByIds(params.getIds());
        } else {
            // 否则提示错误（不导出全部）
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write("请先勾选要导出的角色");
            return;
        }

        // 定义表头和对应字段
        String[] headers = {"ID", "角色名称", "角色描述"};
        String[] columns = {"id", "name", "description"};

        // 导出Excel
        ExcelUtil.exportExcel(response, "角色数据", headers, columns, roles);
    }
}