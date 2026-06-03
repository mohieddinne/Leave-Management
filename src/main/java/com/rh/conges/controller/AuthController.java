package com.rh.conges.controller;

import com.rh.conges.dto.LoginRequest;
import com.rh.conges.dto.LoginResponse;
import com.rh.conges.model.Employee;
import com.rh.conges.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Base64;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final EmployeeService employeeService;

    public AuthController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        String input = request.getEmail(); // getEmail() returns username or email field
        if (input == null || input.isBlank()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        // Convert short alias to email (e.g. "admin" → "admin@company.com")
        String email = resolveEmail(input);
        try {
            Employee employee = employeeService.findByEmail(email);
            String token = Base64.getEncoder().encodeToString(employee.getEmail().getBytes());
            LoginResponse response = new LoginResponse(
                    token,
                    employee.getEmail(),
                    deriveRole(employee),
                    employee.getId(),
                    employee.getFullName()
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    @GetMapping("/me")
    public ResponseEntity<LoginResponse> me(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
        try {
            String token = authHeader.substring(7);
            String email = new String(Base64.getDecoder().decode(token));
            Employee employee = employeeService.findByEmail(email);
            LoginResponse response = new LoginResponse(
                    token,
                    employee.getEmail(),
                    deriveRole(employee),
                    employee.getId(),
                    employee.getFullName()
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    /** If input looks like a short alias (no @), append @company.com */
    private String resolveEmail(String input) {
        if (input.contains("@")) return input;
        return input.toLowerCase() + "@company.com";
    }

    /** Derives role from employee attributes (dev-mode heuristic) */
    private String deriveRole(Employee employee) {
        String email = employee.getEmail() != null ? employee.getEmail().toLowerCase() : "";
        String title = employee.getJobTitle() != null ? employee.getJobTitle().toLowerCase() : "";
        if (email.contains("admin") || title.contains("admin") || title.contains(" rh") || title.equals("rh")) {
            return "ADMIN";
        }
        if (!employee.getSubordinates().isEmpty()
                || title.contains("manager") || title.contains("director")
                || title.contains("chef") || title.contains("head") || title.contains("responsable")) {
            return "MANAGER";
        }
        return "EMPLOYEE";
    }
}
