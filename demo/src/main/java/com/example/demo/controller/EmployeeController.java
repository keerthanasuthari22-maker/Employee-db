package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;



@Controller
public class EmployeeController {

    private final EmployeeRepository repo;

    public EmployeeController(EmployeeRepository repo) {
        this.repo = repo;
    }

    // MENU
    @GetMapping("/menu")
    public String menu() {
        return "menu";
    }

    // CREATE PAGE
    @GetMapping("/create")
    public String createPage() {
        return "create";
    }

    // CREATE EMPLOYEE
    @PostMapping("/create")
    public String createEmployee(@RequestParam String name,
                                 @RequestParam String role,
                                 Model model) {

        Employee emp = new Employee();
        emp.setName(name);
        emp.setRole(role);

        switch (role.toLowerCase()) {
            case "programmer": emp.setSalary(20000); break;
            case "manager": emp.setSalary(25000); break;
            case "tester": emp.setSalary(15000); break;
            default:
                model.addAttribute("error", "Role not allowed");
                return "create";
        }

        repo.save(emp);
        return "menu";
    }

    // DISPLAY
    @GetMapping("/display")
    public String display(Model model) {
        model.addAttribute("emps", repo.findAll());
        return "display";
    }

    // RAISE PAGE
    @GetMapping("/raise")
    public String raisePage() {
        return "raise";
    }

    // RAISE SALARY BY NAME
    @PostMapping("/raise")
    public String raiseSalary(@RequestParam String name,
                              @RequestParam int percent,
                              Model model) {

        if (percent < 1 || percent > 10) {
            model.addAttribute("msg", "Percentage must be between 1 and 10");
            return "raise";
        }

        Employee emp = repo.findAll().stream()
                .filter(e -> e.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);

        if (emp == null) {
            model.addAttribute("msg", "Employee not found");
            return "raise";
        }

        emp.setSalary(emp.getSalary() + emp.getSalary() * percent / 100);
        repo.save(emp);

        model.addAttribute("msg", "Salary updated successfully");
        return "raise";
    }

    // EXIT
    @GetMapping("/exit")
    public String exit() {
        return "thankyou";
    }
}