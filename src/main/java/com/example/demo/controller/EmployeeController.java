package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@RestController // tells this is my api controller
@RequestMapping("/employees") // this is the base URL.. everything starts like this
@CrossOrigin(origins = "*") // allow requests from any app 
public class EmployeeController {

    private final EmployeeRepository repo;

    public EmployeeController(EmployeeRepository repo) {
        this.repo = repo;
    }

    // CREATE
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return repo.save(employee);
    }

    // READ ALL
    @GetMapping
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, 
                               @RequestBody Employee updated) {

    Employee emp = repo.findById(id).orElse(null);

    emp.setFirstName(updated.getFirstName());
    emp.setLastName(updated.getLastName());
    emp.setEmail(updated.getEmail());

    return repo.save(emp);
    }

    @DeleteMapping("/{id}")
public void deleteEmployee(@PathVariable Long id) {
    repo.deleteById(id);
}




}
