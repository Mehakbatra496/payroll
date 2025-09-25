package com.example.pyroll.repository;

import com.example.pyroll.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int save(Employee employee) {
        String sql = "INSERT INTO employee (name, age) VALUES (?, ?)";
        return jdbcTemplate.update(sql, employee.getName(), employee.getAge());
    }

    public List<Employee> findAll() {
        String sql = "SELECT * FROM employee";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Employee.class));
    }

    public Employee findById(int id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Employee.class), id);
    }




    public List<Employee> getAllRepo()
    {
        String query= "select * from employee";
      return  jdbcTemplate.query(query, new BeanPropertyRowMapper<>(Employee.class));
    }








}

