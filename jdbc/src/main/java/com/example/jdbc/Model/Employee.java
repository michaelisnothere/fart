package com.example.jdbc.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("employee")
public class Employee { //create employee class into a entity
//    private int id;
//    private String name;
//    private String department;
//    // Getters and setters
//    public int getId() {
//        return id;
//    }
//    public void setId(int id) {
//        this.id = id;
//    }
//    public String getName() {
//        return name;
//    }
//    public void setName(String name) {
//        this.name = name;
//    }
//    public String getDepartment() {
//        return department;
//    }
//    public void setDepartment(String department) {
//        this.department = department;
//    }
//}
    @Id
    private Integer id; //needs to be a object so we use Integer not a primitive int value
    private String name;
    private String department;
    // Getters and setters
    public Integer getId() {
        return id;
    }

    //If you want to make your class immutable/unchangeable you need to remove
    //setters and getters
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

//variables match tables columns exactly  it is case sensitive
//will not work otherwise