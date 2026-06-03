package com.rh.conges.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

/**
 * DTO for creating or updating an employee.
 * Accepts flat IDs from the frontend instead of nested entity objects.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeCreateDto {

    private String firstName;
    private String lastName;
    private String email;
    private String jobTitle;
    private LocalDate hireDate;
    private Long departmentId;
    private Long managerId;
}
