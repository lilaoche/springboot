package com.example;
// TEST注解的测试方法必须公共、无参、无返回值
import com.example.common.Result;
import com.example.controller.AdminController;
import com.example.controller.AuditController;
import com.example.entity.Audit;
import com.example.entity.Params;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.bind.annotation.RequestBody;

import javax.swing.*;
@RunWith(SpringRunner.class)
@SpringBootTest
class SpringbootApplicationTests {
    @Autowired
    private AdminController adminController;
    @Autowired
    private AuditController auditController;

//    @Test
    void contextLoads() {
//        Result result1 = adminController.logout();
        Result result = auditController.save(new Audit());
        System.out.println(result);
    }
}
