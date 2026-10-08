package com.example.controller;

import cn.hutool.core.util.ObjectUtil;
import com.example.common.AdminSaveOrUpdateDTO;
import com.example.common.AutoLog;
import com.example.common.CaptureConfig;
import com.example.common.Result;
import com.example.entity.Admin;
import com.example.entity.Params;
import com.example.entity.Role;
import com.example.service.AdminService;
import com.example.service.RoleService;
import com.github.pagehelper.PageInfo;
import com.wf.captcha.utils.CaptchaUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
//跨域
@CrossOrigin
//接口的入口
@RestController
//匹配具体的接口地址
@RequestMapping("/admin")
public class AdminController {

    private static final Logger log = LoggerFactory.getLogger(AdminController.class);

    @Resource
    private AdminService adminService;
    @Resource
    private RoleService roleService;

    //不加get或post前端不展示数据
    @PostMapping("/login")
    @AutoLog("登录该系统")
    //定义的login方法就是接口入口
    //HttpServletRequest: 【Tomcat服务器】将【请求协议】中的数据：
    // 1.全部解析出来
    // 2.封装到request对象当中
    public Result login(@RequestBody Admin admin, @RequestParam String key, HttpServletRequest request) {
        // CAPTURE_MAP获取存入的key，与输入的验证码比对
        if (!admin.getVerCode().toLowerCase().equals(CaptureConfig.CAPTURE_MAP.get(key))) {
            // 不相等说明验证不通过
            CaptchaUtil.clear(request);
            return Result.error("验证码不正确");
        }
        Admin loginUser = adminService.login(admin);
        CaptureConfig.CAPTURE_MAP.remove(key);
        return Result.success(loginUser);
    }
    @GetMapping("/count")
    public Result getUserCount() {
        int count = adminService.count();
        return Result.success(count);
    }
    @PostMapping("/register")
    public Result register(@RequestBody AdminSaveOrUpdateDTO adminSaveOrUpdateDTO) {
        adminService.add(adminSaveOrUpdateDTO);
        return Result.success();
    }

    @PostMapping
    public Result save(@RequestBody AdminSaveOrUpdateDTO adminSaveOrUpdateDTO) {
        if (ObjectUtil.isNull(adminSaveOrUpdateDTO.getAdmin())){
            throw new RuntimeException("用户数据不能为空");
        }
        Admin admin = adminSaveOrUpdateDTO.getAdmin();
        // 关键：将 DTO 中的图片路径设置到 Admin 实体
        admin.setAvatar(adminSaveOrUpdateDTO.getAvatar());
        if(admin.getRoleId()!=null){
            Role role = roleService.findRoleById(admin.getRoleId());
            admin.setRoleName(role.getName());
        }
        //如果id为空就新增
        if (admin.getId() == null) {
            adminService.add(adminSaveOrUpdateDTO);
        } else {
            adminService.update(adminSaveOrUpdateDTO);
        }
        return Result.success();
    }

    //查询所有信息的接口
    @GetMapping
    public Result findAll() {
        //表中多条数据用List
        List<Admin> list = adminService.findAll();
        return Result.success(list);
    }


    @GetMapping("/search")
    public Result findBySearch(Params params) {
        //打印日志
        log.info("拦截器已放行，正式调用接口内部，查询管理员信息");
        //PageInfo是分页属性
        PageInfo<Admin> info = adminService.findBySearch(params);
        //手机号的脱敏
        List<Admin> list = info.getList();
//        for (Admin admin : list) {
//            String phone=admin.getPhone();
//            if(phone!=null && phone!=""){
//                String str = phone.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2");
//                admin.setPhone(str);}
//        }
        info.setList(list);
        //返回数据给前端
        return Result.success(info);
    }

    @PostMapping("/logout")
    public Result logout() {
        adminService.logout();
        return Result.success();
    }

    @DeleteMapping("/{id}")
    //@PathVariable映射URL绑定的占位符!
    //通过@PathVariable可以将URL中占位符参数，绑定到控制器处理方法的入参中:URL中的{xxx}占位符可以通过
    //@PathVariable(“xxx”) 绑定到操作方法的入参中
    public Result delete(@PathVariable Integer id) {
        adminService.delete(id);
        return Result.success();
    }
}
