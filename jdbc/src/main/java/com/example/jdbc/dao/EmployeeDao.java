package com.example.jdbc.dao;
import com.example.jdbc.Model.Employee;
import java.util.List;

// interface EmployeeDao.java
public interface EmployeeDao {
    void save(Employee emp);
    Employee getById(int id);
    List<Employee> getAll();
    void update(Employee emp);
    void delete(int id);
}
