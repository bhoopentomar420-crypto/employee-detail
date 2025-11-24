package com.example.employeedetail;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String sex;
    private Double nosalry;

    public Employee() {
    }

    public Employee(Long id, String name, String sex, Double nosalry) {
        this.id = id;
        this.name = name;
        this.sex = sex;
        this.nosalry = nosalry;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public Double getNosalry() {
        return nosalry;
    }

    public void setNosalry(Double nosalry) {
        this.nosalry = nosalry;
    }
}
