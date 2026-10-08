package com.example.dao;

import com.example.entity.Admin;
import com.example.entity.Params;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;
import java.util.Map;

//持久层(最底层)的数据
@Repository
public interface AdminDao extends Mapper<Admin> {
    int count();
    List<Admin> findBySearch(@Param("params") Params params,@Param("sortMap") Map<String, String> sortMap);
    //1.基于注解的方式
    @Select("select * from admin where name = #{name} limit 1")
    Admin findByName(@Param("name") String name);

    @Select("select * from admin where (name = #{name} or phone = #{name}) and password = #{password} limit 1")
    Admin findByNameAndPassword(@Param("name") String name, @Param("password") String password);
}
