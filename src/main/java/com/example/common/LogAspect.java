package com.example.common;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.entity.Admin;
import com.example.entity.Log;
import com.example.service.LogService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 处理切面的“监控”
 */
//@Component注解表明1个类会作为组件类，并告知Spring要为这个类创建bean，
//使用@Component注解在一个类上，表示将此类标记为Spring容器中的一个Bean。（相当于创建对象）
@Component
// 项目中经常会用到诸如权限验证、数据过滤、拦截请求、方法增强等，如果在所有方法中都加入这些逻辑，显然会产生大量重复代码，
// 所以就需要用到@Aspect注解，标注该类是一个切面类
// 如果把一个方法或者程序的执行看成是一条线，那么整个过程中总有那么几个关键点需要进行重复和相似的操作
// 比如说权限验证等，我们就可以自己再声明一个类，类中的方法专门用来在这些关键节点中添加重复逻辑
@Aspect
public class LogAspect {

    @Resource
    private LogService logService;

    //@Before :在切点方法（Run（））执行前。
    //@After：在切点方法（Run（））执行后。
    //@Around：环绕增强 ，切入点方法（Run（））之前之后都执行
    @Around("@annotation(autoLog)")
      //ProceedingJoinPoint继承了Joinpoint，所有ProceedingJoinPoint具有连接点的特性
      //ProceedingJoinPoint只能在循环通知中使用,并且将结果返回，如果不返回相当于结果再此被拦截，请求方收到的就是空数据
      //ProceedingJoinPoint作为通知方法的参数被传入
    public Object doAround(ProceedingJoinPoint joinPoint, AutoLog autoLog) throws Throwable {

        // 操作内容，我们在注解里已经定义了value()，然后再需要切入的接口上面去写上对应的操作内容即可
        String name = autoLog.value();
        // 操作时间（当前时间）
        String time = DateUtil.now();
        // 操作人
        String username = "";
        Admin user = JwtTokenUtils.getCurrentUser();
        if (ObjectUtil.isNotNull(user)) {
            username = user.getName();
        }
        // 操作人IP
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String ip = request.getRemoteAddr();

        // 执行具体的接口
        Result result = (Result) joinPoint.proceed();

        Object data = result.getData();
        if (data instanceof Admin) {
            Admin admin = (Admin) data;
            username = admin.getName();
        }


        // 再去往日志表里写一条日志记录
        Log log = new Log(null, name, time, username, ip);
        logService.add(log);

        // 返给前端
        return result;
    }
}
