package com.example.dao;

import com.example.entity.Params;
import com.example.entity.Type;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;


@Repository
public interface TypeDao extends Mapper<Type> {

    List<Type> findBySearch(@Param("params") Params params);

    List<Type> selectById(@Param("ids") List<String> ids);
    // 新增方法：根据名称列表查询已存在的名称
    List<String> findExistingNames(@Param("names") List<String> names);
}
