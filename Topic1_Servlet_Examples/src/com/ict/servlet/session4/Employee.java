package com.ict.servlet.session4;

import java.io.Serializable;

/**
 * Session 4: Understanding Java Beans
 * A simple JavaBean: no-arg constructor, implements Serializable, getters/setters.
 */
public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String department;

    public Employee() {
        // no-arg constructor
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
