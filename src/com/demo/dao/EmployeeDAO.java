package com.demo.dao;

import java.util.List;

import com.demo.model.Employee;

public interface EmployeeDAO {
    void addEmployee(Employee employee) throws Exception;
    Employee getEmployeeById(int id) throws Exception;
    List<Employee> getAllEmployees() throws Exception;
    void updateEmployee(Employee employee) throws Exception;
    void deleteEmployee(int id) throws Exception;
}
