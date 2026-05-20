package com.gopal.employee_management_api.service;

import com.gopal.employee_management_api.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    List<Employee> employees = new ArrayList<>();

    //GET
    public List<Employee> getEmployees() {
        return employees;
    }

    //GET BY ID
    public Employee getEmployeeById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    //ADD
    public Employee addEmployee(Employee employee) {
        employees.add(employee);
        return employee;
    }

    //UPDATE
    public String updateEmployee(int id, Employee updatedEmployee) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.setName(updatedEmployee.getName());
                e.setEmail(updatedEmployee.getEmail());
                e.setDepartment(updatedEmployee.getDepartment());
                e.setSalary(updatedEmployee.getSalary());
                return "Employee Updated";
            }
        }
        return "Employee Not Found";
    }

    //DELETE
    public String deleteEmployee(int id) {
        employees.removeIf(e -> e.getId() == id);
        return "Employee Deleted";
    }
}
