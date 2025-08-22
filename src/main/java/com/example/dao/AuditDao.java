package com.example.dao;

import com.example.entity.ApprovalStep;
import com.example.entity.Audit;
import com.example.entity.Params;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;


@Repository
public interface AuditDao extends Mapper<Audit> {

    List<Audit> findBySearch(@Param("params") Params params);

    //增加审批步骤
    int insertApprovalStep(ApprovalStep approvalStep);

    //查询审批步骤
    List<ApprovalStep> findApprovalStep(ApprovalStep approvalStep);

    //查询详情
    Audit findById(Integer id);
}
