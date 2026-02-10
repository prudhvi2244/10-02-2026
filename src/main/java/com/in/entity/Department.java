package com.in.entity;

import jakarta.persistence.*;

@Entity
public class Department {
    public Department(String dname) {
        this.dname = dname;
    }

    public Long getDid() {
        return did;
    }

    public void setDid(Long did) {
        this.did = did;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long did;

    public Department() {
    }

    private String dname;

}
