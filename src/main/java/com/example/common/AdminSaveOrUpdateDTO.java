package com.example.common;


import com.example.entity.Admin;

public class AdminSaveOrUpdateDTO {

    private String operationname;

    private Admin admin;
    // 添加avatar字段
    private String avatar;
    public String getOperationname() {
        return operationname;
    }

    public void setOperationname(String operationname) {
        this.operationname = operationname;
    }

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    // 添加avatar的getter方法
    public String getAvatar() {
        return avatar;
    }

    // 添加avatar的setter方法
    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
