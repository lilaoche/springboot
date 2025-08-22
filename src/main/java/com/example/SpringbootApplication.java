package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tk.mybatis.spring.annotation.MapperScan;


//@SpringBootApplication表示这是一个项目启动类
@SpringBootApplication
//不扫这个包会报错：
// Consider defining a bean of type 'com.example.dao.AdminDao' in your configuration.
@MapperScan("com.example.dao")
//Application入口类中会有main方法
public class SpringbootApplication {
    //private为了防止其他类使用此类的日志对象
    //static为了让每个类中的日志对象只生成一份
    //final为了避免日志对象被修改
    //LoggerFactory.getLogger在IDE控制台打印日志
    private static final Logger log = LoggerFactory.getLogger(SpringbootApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(SpringbootApplication.class, args);
        log.info("项目启动成功");

    }

}
