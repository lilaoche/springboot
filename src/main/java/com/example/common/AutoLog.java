package com.example.common;

import java.lang.annotation.*;

//@Target 说明了Annotation所修饰的对象范围：
//取值(ElementType)有：
//　　　　1.CONSTRUCTOR:用于描述构造器
//　　　　2.FIELD:用于描述域
//　　　　3.LOCAL_VARIABLE:用于描述局部变量
//　　　　4.METHOD:用于描述方法
//　　　　5.PACKAGE:用于描述包
//　　　　6.PARAMETER:用于描述参数
//　　　　7.TYPE:用于描述类、接口(包括注解类型) 或enum声明
@Target(ElementType.METHOD)
///RetentionPolicy.RUNTIME：注解不仅被保存到class文件中，jvm加载class文件之后，仍然存在
@Retention(RetentionPolicy.RUNTIME)
//@Deprecated是用来标注某个类或者方法不建议再继续使用
//@Documented只能用在注解上，
// 如果一个注解@B，被@Documented标注，那么被@B修饰的类，生成JavaDoc文档时，会显示@B。
// 如果@B没有被@Documented标注，最终生成的文档中就不会显示@B。
@Documented
//使用@interface自定义注解时，自动继承了java.lang.annotation.Annotation接口
public @interface AutoLog {
    String value() default "";
}
