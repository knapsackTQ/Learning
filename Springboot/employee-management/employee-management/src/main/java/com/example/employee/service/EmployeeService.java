package com.example.employee.service;

import com.example.employee.dto.EmployeeRequest;
import com.example.employee.dto.EmployeeResponse;
import com.example.employee.entity.Employee;
import com.example.employee.entity.Role;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final PasswordEncoder passwordEncoder;

    public EmployeeService(EmployeeRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public EmployeeResponse create(EmployeeRequest request) {
        String code = request.employeeCode().trim().toUpperCase();
        String email = request.email().trim().toLowerCase();

        if (repository.existsByEmployeeCodeIgnoreCase(code)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Employee code already exists");
        }
        if (repository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        String rawPassword = (request.password() != null && !request.password().isBlank())
                ? request.password()
                : "Temp@1234";

        Employee employee = new Employee(
                code,
                request.fullName().trim(),
                email,
                passwordEncoder.encode(rawPassword),
                request.department().trim(),
                request.designation().trim(),
                request.joiningDate(),
                request.salary(),
                request.role() != null ? request.role() : Role.EMPLOYEE,
                request.active() != null ? request.active() : true
        );
        return EmployeeResponse.from(repository.save(employee));
    }

    public List<EmployeeResponse> getAll() {
        return repository.findAll().stream()
                .map(EmployeeResponse::from)
                .toList();
    }

    public EmployeeResponse getById(Long id) {
        return EmployeeResponse.from(findEntityById(id));
    }

    public EmployeeResponse getByEmail(String email) {
        Employee employee = repository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee profile not found"));
        return EmployeeResponse.from(employee);
    }

    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee existing = findEntityById(id);
        String code = request.employeeCode().trim().toUpperCase();
        String email = request.email().trim().toLowerCase();

        if (repository.existsByEmployeeCodeIgnoreCaseAndIdNot(code, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Another employee already uses this code");
        }
        if (repository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Another employee already uses this email");
        }

        existing.setEmployeeCode(code);
        existing.setFullName(request.fullName().trim());
        existing.setEmail(email);
        existing.setDepartment(request.department().trim());
        existing.setDesignation(request.designation().trim());
        existing.setJoiningDate(request.joiningDate());
        existing.setSalary(request.salary());

        if (request.role() != null) {
            existing.setRole(request.role());
        }
        if (request.active() != null) {
            existing.setActive(request.active());
        }
        if (request.password() != null && !request.password().isBlank()) {
            existing.setPassword(passwordEncoder.encode(request.password()));
        }

        return EmployeeResponse.from(repository.save(existing));
    }

    public EmployeeResponse deactivate(Long id) {
        Employee existing = findEntityById(id);
        existing.setActive(false);
        return EmployeeResponse.from(repository.save(existing));
    }

    private Employee findEntityById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found with id: " + id));
    }
}
