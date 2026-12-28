package com.example.employee.dto;

import com.example.employee.entity.Employee;
import com.example.employee.entity.Role;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeResponse(
        Long id,
        String employeeCode,
        String fullName,
        String email,
        String department,
        String designation,
        LocalDate joiningDate,
        BigDecimal salary,
        Role role,
        Boolean active
) {
    public static EmployeeResponse from(Employee e) {
        return new EmployeeResponse(
                e.getId(),
                e.getEmployeeCode(),
                e.getFullName(),
                e.getEmail(),
                e.getDepartment(),
                e.getDesignation(),
                e.getJoiningDate(),
                e.getSalary(),
                e.getRole(),
                e.getActive()
        );
    }
}
