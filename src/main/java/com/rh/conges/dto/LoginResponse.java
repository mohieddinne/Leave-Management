package com.rh.conges.dto;

/**
 * Auth response matching the frontend AuthUser shape:
 * { token, username, role, employeeId, fullName }
 */
public class LoginResponse {

    private String token;
    private String username;
    private String role;
    private Long employeeId;
    private String fullName;

    public LoginResponse() {
    }

    public LoginResponse(String token, String username, String role, Long employeeId, String fullName) {
        this.token = token;
        this.username = username;
        this.role = role;
        this.employeeId = employeeId;
        this.fullName = fullName;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}
