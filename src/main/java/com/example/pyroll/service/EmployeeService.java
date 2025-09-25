package com.example.pyroll.service;

import com.example.pyroll.enums.UserRole;
import com.example.pyroll.model.Employee;
import com.example.pyroll.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
//service layer

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo; //DI

    List ls=new ArrayList();

    public int saveEmployee(Employee analyst) {

        analyst.setRole(UserRole.ANALYST);
        return repo.save(analyst);

    }

    public List<Employee> getAllEmployees() {
//        return ls;
     return repo.getAllRepo();

    }














    public String deleteServiceMehtod()
    {
        ls.clear();
        return "Deleted successfully";
    }

public String delete(int id)
{
    ls.remove(id);
    return "Deleted successfully";
}


//
//    public void addEmployee(Employee employee) {
//        repo.save(employee);
//    }


}
