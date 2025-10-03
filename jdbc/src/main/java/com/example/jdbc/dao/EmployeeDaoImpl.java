package com.example.jdbc.dao;

import com.example.jdbc.Model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
// implementation EmployeeDaoImpl.java
@Repository
public class EmployeeDaoImpl implements EmployeeDao {
    @Autowired //
    private JdbcTemplate jdbcTemplate; //this is class is injected using autowired anotation
    private RowMapper<Employee> rowMapper = (rs, rowNum) -> { //mapper uses a arrow function using lambda function intergrated using functional interface
        Employee e = new Employee(); //data comes from resultset. it is returned as rows and column
        e.setId(rs.getInt("id")); //columns are being set but need resultset to get the values
        e.setName(rs.getString("name")); //FUNCTIONNal interface
        e.setDepartment(rs.getString("department"));
        return e;
    };
    public void save(Employee emp) {
        jdbcTemplate.update("INSERT INTO employee VALUES (?, ?, ?)",
                emp.getId(), emp.getName(), emp.getDepartment());
    }
    public Employee getById(int id) {
        return jdbcTemplate.queryForObject("SELECT * FROM employee WHERE id = ?", rowMapper, id);
    }
    public List<Employee> getAll() {
        return jdbcTemplate.query("SELECT * FROM employee", rowMapper);
    }
    public void update(Employee emp) {
        jdbcTemplate.update("UPDATE employee SET name=?, department=? WHERE id=?",
                emp.getName(), emp.getDepartment(), emp.getId());
    }
    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM employee WHERE id=?", id);
    }
}