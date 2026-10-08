package com.example.entity;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;

@Table(name = "role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    //前端prop属性取roleName
    private String name;

    @Column(name = "description")
    @NotBlank(message = "description 不能为空，请填写描述信息")
    private String description;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}