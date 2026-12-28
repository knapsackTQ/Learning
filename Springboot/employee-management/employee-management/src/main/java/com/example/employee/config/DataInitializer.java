package com.example.employee.config;

import com.example.employee.entity.Employee;
import com.example.employee.entity.Role;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final EmployeeRepository repository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(EmployeeRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!repository.existsByEmailIgnoreCase("admin@company.com")) {
            repository.save(new Employee(
                    "EMP001", "System Admin", "admin@company.com",
                    passwordEncoder.encode("Admin@123"),
                    "Administration", "Admin", LocalDate.now(),
                    new BigDecimal("120000.00"), Role.ADMIN, true
            ));
        }
        if (!repository.existsByEmailIgnoreCase("hr@company.com")) {
            repository.save(new Employee(
                    "EMP002", "HR Manager", "hr@company.com",
                    passwordEncoder.encode("Hr@12345"),
                    "Human Resources", "HR Lead", LocalDate.now(),
                    new BigDecimal("85000.00"), Role.HR, true
            ));
        }
    }
}
