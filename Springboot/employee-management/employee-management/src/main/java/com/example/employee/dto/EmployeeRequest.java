package com.example.employee.dto;

import com.example.employee.entity.Role;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequest(
        @NotBlank(message = "Employee code is required")
        String employeeCode,

        @NotBlank(message = "Full name is required")
        String fullName,

        @NotBlank(message = "Email is required")
        @Email(message = "Enter a valid email address")
        String email,

        String password,

        @NotBlank(message = "Department is required")
        String department,

        @NotBlank(message = "Designation is required")
        String designation,

        @NotNull(message = "Joining date is required")
        LocalDate joiningDate,

        @NotNull(message = "Salary is required")
        @DecimalMin(value = "0.00", message = "Salary cannot be negative")
        BigDecimal salary,

        Role role,
        Boolean active
) {}