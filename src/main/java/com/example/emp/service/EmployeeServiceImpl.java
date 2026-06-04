package com.example.emp.service;
import com.example.emp.entity.Employee;
import com.example.emp.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl
        implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(
            EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Employee not found"));
    }

    @Override
    public Employee updateEmployee(
            Long id,
            Employee employee) {

        Employee existingEmployee =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee not found"));

        existingEmployee.setName(
                employee.getName());

        existingEmployee.setDepartment(
                employee.getDepartment());

        existingEmployee.setSalary(
                employee.getSalary());

        return repository.save(
                existingEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}