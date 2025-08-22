package com.example.controller;

import com.example.common.Result;
import com.example.dao.AdminDao;
import com.example.dao.AuditDao;
import com.example.entity.Admin;
import com.example.entity.ApprovalStep;
import com.example.entity.Audit;
import com.example.entity.Params;
import com.example.service.AuditService;
import com.github.pagehelper.PageInfo;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/audit")
public class AuditController {

    @Resource
    private AuditService auditService;
    @Resource
    private AdminDao adminDao;
    @Resource
    private AuditDao auditDao;

    @Transactional
    @PostMapping
    public Result save(@RequestBody Audit audit) {
        audit.setStatus("待审核");
        if (audit.getId() == null) {
            auditService.add(audit);
            //插入审批步骤表
            ApprovalStep add = new ApprovalStep();
            add.setAuditId(audit.getId().longValue());
            add.setReason(audit.getName());
            add.setUserName(audit.getUserName());
            add.setCreateTime(new Date());
            add.setStatus(audit.getStatus());
            add.setStepOrder(0);
            add.setRole("submitter");
            auditDao.insertApprovalStep(add);
        } else {
            auditService.update(audit);
            ApprovalStep con = new ApprovalStep();
            con.setAuditId(audit.getId().longValue());
            List<ApprovalStep> approvalStep = auditDao.findApprovalStep(con);
            ApprovalStep add = new ApprovalStep();
            add.setAuditId(audit.getId().longValue());
            add.setReason(audit.getName());
            add.setUserName(audit.getUserName());
            add.setCreateTime(new Date());
            add.setStatus(audit.getStatus());
//            add.setComment(audit.getReason());
            add.setStepOrder(approvalStep.size());
            add.setRole("submitter");
            auditDao.insertApprovalStep(add);
        }
        return Result.success();
    }

    @Transactional
    @PostMapping("/admin")
    public Result update(@RequestBody Audit audit) {
        audit.setApprovetime(new Date());
        auditService.update(audit);
        //插入审批步骤表
        ApprovalStep con = new ApprovalStep();
        con.setAuditId(audit.getId().longValue());
        List<ApprovalStep> approvalStep = auditDao.findApprovalStep(con);
        ApprovalStep add = new ApprovalStep();
        add.setAuditId(audit.getId().longValue());
//        add.setReason(audit.getName());
        add.setUserName(audit.getUserName());
//        add.setCreateTime(new Date());
        add.setStatus(audit.getStatus());
        add.setComment(audit.getReason());
        add.setStepOrder(approvalStep.size());
        add.setRole("approver");
        add.setApprovetime(audit.getApprovetime());
        auditDao.insertApprovalStep(add);
        return Result.success();
    }

    @GetMapping("/search")
    public Result findBySearch(Params params) {
        PageInfo<Audit> info = auditService.findBySearch(params);
        return Result.success(info);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        auditService.delete(id);
        return Result.success();
    }

    //查询审批人
    @GetMapping("/approvers")
    public Result getApprovers(Params params) {
        List<Admin> bySearch = adminDao.findBySearch(params, null);
        return Result.success(bySearch);
    }

    //获取审批节点
    @GetMapping("/approval-steps")
    public Result getApproverNodes(ApprovalStep approvalStep) {
        List<ApprovalStep> approvalStepList = auditDao.findApprovalStep(approvalStep);
        return Result.success(approvalStepList);
    }

}
