package com.example.demo.controller;

import java.util.Optional;

import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;



@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private final EmployeeRepository repo;

    public EmployeeRestController(EmployeeRepository repo) {
        this.repo = repo;
    }

    // =========================
    // CREATE EMPLOYEE (POST)
    // =========================
    @PostMapping("/employees")
    public String createEmployee(@RequestBody Employee emp) {

        switch (emp.getRole().toLowerCase()) {
            case "programmer":
                emp.setSalary(20000);
                break;
            case "manager":
                emp.setSalary(25000);
                break;
            case "tester":
                emp.setSalary(15000);
                break;
            default:
                return "Role not allowed";
        }

        repo.save(emp);
        return "Employee created successfully";
    }

    // =========================
    // UPDATE EMPLOYEE (PUT)
    // =========================
    @PutMapping("/employees/{id}")
    public String updateEmployee(@PathVariable Long id,
                                 @RequestBody Employee updatedEmp) {

        Optional<Employee> opt = repo.findById(id);

        if (opt.isEmpty()) {
            return "Employee ID not found";
        }

        Employee emp = opt.get();

        // update name if provided
        if (updatedEmp.getName() != null) {
            emp.setName(updatedEmp.getName());
        }

        // update role (and salary)
        if (updatedEmp.getRole() != null) {
            emp.setRole(updatedEmp.getRole());

            switch (updatedEmp.getRole().toLowerCase()) {
                case "programmer":
                    emp.setSalary(20000);
                    break;
                case "manager":
                    emp.setSalary(25000);
                    break;
                case "tester":
                    emp.setSalary(15000);
                    break;
                default:
                    return "Role not allowed";
            }
        }

        repo.save(emp);
        return "Employee updated successfully";
    }

    // =========================
    // DELETE EMPLOYEE (DELETE)
    // =========================
    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        if (!repo.existsById(id)) {
            return "Employee ID not found";
        }

        repo.deleteById(id);
        return "Employee deleted successfully";
    }
}