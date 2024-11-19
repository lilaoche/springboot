package com.example.common;


import com.example.entity.Admin;

public class AdminSaveOrUpdateDTO {

    private String operationname;

    private Admin admin;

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
}
