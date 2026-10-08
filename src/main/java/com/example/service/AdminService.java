package com.example.service;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.example.common.AdminSaveOrUpdateDTO;
import com.example.common.JwtTokenUtils;
import com.example.common.LoginInfoConfig;
import com.example.dao.AdminDao;
import com.example.entity.Admin;
import com.example.entity.Params;
import com.example.exception.CustomException;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminService {

    // @Resource注解类似于@Autowired注解，都用来声明需要自动装配的bean，区别在于：
    // @Autowired是【类型】驱动的注入，
    // @Resource是【名称】驱动的注入，所以前者存在多bean问题，而后者，只要保证bean命名唯一就不会出现多bean的问题。
    // Resource注解一般用在类属性或者setter方法上声明属性需要自动装配，
    //如果在Resource注解中指定了bean的名称，则Spring会只按注解中的bame属性查找合适对象，然后进行装配。
    //如果注解中没有指定名称，先按类属性的变量名查找，如果还是未找到，则按类型进行查找
    @Resource
    private AdminDao adminDao;
    public int count() {
        return adminDao.count();
    }
    public List<Admin> findAll() {
        //查询数据库里所有的数据，返回到前端
        return adminDao.selectAll();
    }

    public PageInfo<Admin> findBySearch(Params params) {
        // 开启分页查询
        PageHelper.startPage(params.getPageNum(), params.getPageSize());
        // 接下来的查询会自动按照当前开启的分页设置来查询
        //返回的数据不止一条，所以用List
        Map<String, String> sortMap = new HashMap<>();
        if(params.getOrderKey()!=null && params.getOrderType()!=null){
            String[] keys = params.getOrderKey().split(",");
            String[] types = params.getOrderType().split(",");
            for (int i = 0; i < keys.length; i++) {
                sortMap.put(keys[i], types[i]);
            }
        }

        List<Admin> list = adminDao.findBySearch(params,sortMap);
        return PageInfo.of(list);
    }

    public void add(AdminSaveOrUpdateDTO adminSaveOrUpdateDTO) {

        Admin admin = adminSaveOrUpdateDTO.getAdmin();
        // 1. 用户名一定要有，否则不让新增（后面需要用户名登录）
        if (admin.getName() == null || "".equals(admin.getName())) {
            throw new CustomException("用户名不能为空");
        }
        // 2. 进行重复性判断，同一名字的管理员不允许重复新增：只要根据用户名去数据库查询一下就可以了
        Admin user = adminDao.findByName(admin.getName());
        if (user != null) {
            // 说明已经有了，这里我们就要提示前台不允许新增了
            throw new CustomException("该用户名已存在，请更换用户名");
        }
        // 初始化一个密码
        if (admin.getPassword() == null) {
//            admin.setPassword("123456");
            // 校验手机号是否存在且长度足够
            if (admin.getPhone() == null || admin.getPhone().length() < 6) {
                throw new CustomException("手机号格式不正确，无法生成初始密码");
            }
            // 截取手机号后6位作为初始密码
            admin.setPassword(admin.getPhone().substring(admin.getPhone().length() - 6));
        }
        adminDao.insertSelective(admin);
    }

    public void update(AdminSaveOrUpdateDTO adminSaveOrUpdateDTO) {
        Admin admin = adminSaveOrUpdateDTO.getAdmin();
        adminDao.updateByPrimaryKeySelective(admin);
    }

    public void delete(Integer id) {
        String userToken = LoginInfoConfig.CURRENT_USER_MAP.get(id);
        if (StrUtil.isNotBlank(userToken)) {
            throw new CustomException("该用户正在登录，不能删除");
        }
        adminDao.deleteByPrimaryKey(id);
    }

    public Admin login(Admin admin) {
        // 1. 进行一些非空判断
        if (admin.getName() == null || "".equals(admin.getName())) {
            throw new CustomException("用户名不能为空");
        }
        if (admin.getPassword() == null || "".equals(admin.getPassword())) {
            throw new CustomException("密码不能为空");
        }
        // 2. 从数据库里面根据这个用户名和密码去查询对应的管理员信息，
        Admin user = adminDao.findByNameAndPassword(admin.getName(), admin.getPassword());
        if (user == null) {
            // 如果查出来没有，那说明输入的用户名或者密码有误，提示用户，不允许登录
            throw new CustomException("用户名或密码输入错误");
        }
        // 如果查出来了有，那说明确实有这个管理员，而且输入的用户名和密码都对；
        // JwtTokenUtils.genToken()生成该登录用户对应的token，然后跟着user一起返回到前台
        String token = JwtTokenUtils.genToken(user.getId().toString(), user.getPassword());
        user.setToken(token);

        LoginInfoConfig.CURRENT_USER_MAP.put(user.getId(), token);
        //返回信息给前台，对应AdminController.java中的return Result.success(loginUser)
        return user;
    }

    public Admin findById(Integer id) {
        return adminDao.selectByPrimaryKey(id);
    }

    public void logout() {
        Integer currentUserId = JwtTokenUtils.getCurrentUserId();
        if (ObjectUtil.isNotNull(currentUserId)) {
            LoginInfoConfig.CURRENT_USER_MAP.remove(currentUserId);
        }
    }

    public int selectRoleCount(Integer id) {
        Admin admin = new Admin();
        admin.setRoleId(id);
        return adminDao.selectCount(admin);
    }
}
