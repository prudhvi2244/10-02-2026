package com.in.entity;


import jakarta.persistence.*;

@Entity
public class Employee {
    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Employee(String ename, Department department) {
        this.ename = ename;
        this.department = department;
    }

    public Employee() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long eid;
    private String ename;
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
