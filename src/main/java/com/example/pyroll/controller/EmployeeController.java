package com.example.pyroll.controller;

import com.example.pyroll.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.pyroll.model.Employee;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService service; //DI



    @PostMapping("add-me")   //http:localhost:9091/add-me
    public int addEmployee(@Valid @RequestBody Employee employee) {
        int st=service.saveEmployee(employee); //1, mehak, 10

        System.out.println("----------------------------------------------"+employee.getName());
        return st;
    }

    @DeleteMapping("delete-me")
    public String delete() {

       return service.deleteServiceMehtod();

    }

    @DeleteMapping("delete-one/{id}")
    public String deleteOne(@PathVariable int id) { // id received

         return service.delete(id);

    }

    @GetMapping("get-all") // http://localhost:9091/get-all
    public List<Employee> getAll() {
        return service.getAllEmployees();
    }
//
//    @PostMapping("add-me")
//    public String create(@RequestBody Employee employee) {
//        service.addEmployee(employee);
//        return "Employee added!";
//    }

    @GetMapping("health") // http://localhost:9091/get-all
    public String gethealth() {
        return "Beautiful Life";
    }
    // completed
}
