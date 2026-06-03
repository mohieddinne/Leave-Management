package com.rh.conges.dto;

public class LoginRequest {

    private String username; // frontend sends "username" (used as email)
    private String email;    // kept for backward compatibility
    private String password;

    public LoginRequest() {
    }

    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /** Returns the effective email: prefers email field, falls back to username */
    public String getEmail() {
        return (email != null && !email.isBlank()) ? email : username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
