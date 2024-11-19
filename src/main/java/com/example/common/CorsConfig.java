package com.example.common;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
//    作用： 将对象存入spring的ioc容器中，
//    @Bean是用在方法上，将当前方法的返回值对象放到容器当中
//    @Bean创建对象是交给我们自己来控制

//    使用位置: @Bean一般出现在方法上面，也可用于自定义注解上。
//    修饰的方法的位置： 使用@Bean修饰的方法，
//    可以放在@controller、@Service、@Component、@Configuration、@Repository修饰的类当中，
//    这样项目在启动的时候，@Bean方法返回的对象也会立马存入容器当中！放在启动类也是可以的哦！光通过@Bean是无法将对象放入容器当中的！

//    对象名： 默认注入到容器当中的对象id（有的也叫做名称）是方法名，

//    但是如果需要显式命名，则可以在注解上使用 name 属性（或其别名{value}）。
//    比如：@Bean(name = "名称")或者@Bean("名称")，
//    当然也可以有多个名称@Bean(name = { "dataSource1", "dataSource2", "dataSource3" })
//    所属： @Bean属于spring当中的注解，在spring-context包下，而并非springboot！

//    对方法的要求： 可以使用static final修饰、但是有个前提方法一定要有返回值，否则启动报错！
    @Bean
//    CorsFilter是Spring提供的跨域过滤器
    public CorsFilter corsFilter() {
        //地址基于跨域的配置来源
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.addAllowedOrigin("*"); // 1 设置访问源地址
        corsConfiguration.addAllowedHeader("*"); // 2 设置访问源请求头
        corsConfiguration.addAllowedMethod("*"); // 3 设置访问源请求方法
        source.registerCorsConfiguration("/**", corsConfiguration); // 4 对接口配置跨域设置
        return new CorsFilter(source);
    }
}
