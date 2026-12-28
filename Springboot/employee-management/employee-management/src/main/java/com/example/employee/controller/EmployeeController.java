package com.example.employee.controller;

import com.example.employee.dto.EmployeeRequest;
import com.example.employee.dto.EmployeeResponse;
import com.example.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // EMPLOYEE: view own profile only
    @GetMapping("/me")
    public EmployeeResponse getMyProfile(Authentication authentication) {
        return employeeService.getByEmail(authentication.getName());
    }

    // ADMIN / HR: create employee
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponse createEmployee(@Valid @RequestBody EmployeeRequest request) {
        return employeeService.create(request);
    }

    // ADMIN / HR: list all employees
    @GetMapping
    public List<EmployeeResponse> getAllEmployees() {
        return employeeService.getAll();
    }

    // ADMIN / HR: view one employee by ID
    @GetMapping("/{id}")
    public EmployeeResponse getEmployeeById(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    // ADMIN / HR: update employee
    @PutMapping("/{id}")
    public EmployeeResponse updateEmployee(@PathVariable Long id,
                                           @Valid @RequestBody EmployeeRequest request) {
        return employeeService.update(id, request);
    }

    // ADMIN / HR: deactivate employee
    @PatchMapping("/{id}/deactivate")
    public EmployeeResponse deactivateEmployee(@PathVariable Long id) {
        return employeeService.deactivate(id);
    }
}
