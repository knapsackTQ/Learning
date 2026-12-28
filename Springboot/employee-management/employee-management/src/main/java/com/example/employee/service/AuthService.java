package com.example.employee.service;

import com.example.employee.dto.AuthResponse;
import com.example.employee.dto.EmployeeResponse;
import com.example.employee.dto.LoginRequest;
import com.example.employee.dto.RegisterRequest;
import com.example.employee.entity.Employee;
import com.example.employee.entity.Role;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class AuthService {

    private final EmployeeRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(EmployeeRepository repository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public EmployeeResponse register(RegisterRequest request) {
        String code = request.employeeCode().trim().toUpperCase();
        String email = request.email().trim().toLowerCase();

        if (repository.existsByEmployeeCodeIgnoreCase(code)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Employee code already exists");
        }
        if (repository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered");
        }

        // Self-registration always assigns EMPLOYEE role
        Employee employee = new Employee(
                code,
                request.fullName().trim(),
                email,
                passwordEncoder.encode(request.password()),
                request.department().trim(),
                request.designation().trim(),
                request.joiningDate() != null ? request.joiningDate() : LocalDate.now(),
                request.salary() != null ? request.salary() : BigDecimal.ZERO,
                Role.EMPLOYEE,
                true
        );

        return EmployeeResponse.from(repository.save(employee));
    }

    public AuthResponse login(LoginRequest request) {
        String email = request.email().trim().toLowerCase();
        Employee employee = repository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));

        if (!Boolean.TRUE.equals(employee.getActive())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Account is deactivated");
        }

        if (!passwordEncoder.matches(request.password(), employee.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        String token = jwtService.generateToken(employee.getEmail(), employee.getRole().name());
        return new AuthResponse(token, "Bearer", jwtService.getExpirationMs());
    }
}
