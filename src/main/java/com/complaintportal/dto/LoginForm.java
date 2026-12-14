package com.complaintportal.dto;

import com.complaintportal.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class LoginForm {

    @NotBlank(message = "Please enter your email.")
    @Pattern(regexp = RegisterForm.EMAIL_PATTERN, message = "Please enter a valid email address.")
    private String email;

    @NotBlank(message = "Please enter your password.")
    private String password;

    @NotNull(message = "Please select a role.")
    private Role role = Role.STUDENT;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
