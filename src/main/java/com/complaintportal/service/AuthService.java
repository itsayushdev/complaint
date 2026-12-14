package com.complaintportal.service;

import com.complaintportal.dto.LoginForm;
import com.complaintportal.dto.RegisterForm;
import com.complaintportal.model.Role;
import com.complaintportal.model.User;
import com.complaintportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final String adminMasterPassword;

    public AuthService(UserRepository users,
                       PasswordEncoder passwordEncoder,
                       @Value("${app.admin-master-password}") String adminMasterPassword) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.adminMasterPassword = adminMasterPassword;
    }

    public User register(RegisterForm form) {
        if (!form.getPassword().equals(form.getConfirmPassword())) {
            throw new PortalException("Passwords do not match.");
        }
        if (form.getRole() == Role.ADMIN && !adminMasterPassword.equals(form.getMasterPassword())) {
            throw new PortalException("Invalid admin master password.");
        }

        String email = normalize(form.getEmail());
        if (users.existsByEmail(email)) {
            throw new PortalException("This email is already registered.");
        }

        User user = new User(form.getFullName().trim(), email,
                passwordEncoder.encode(form.getPassword()), form.getRole());
        try {
            return users.save(user);
        } catch (DataIntegrityViolationException e) {
            // Two sign-ups with the same email at the same moment
            throw new PortalException("This email is already registered.");
        }
    }

    /** Students can log in with any password; admins must match theirs. */
    public User login(LoginForm form) {
        String email = normalize(form.getEmail());

        if (form.getRole() == Role.STUDENT) {
            return users.findByEmailAndRole(email, Role.STUDENT)
                    .orElseThrow(() -> new PortalException("No student account found with this email."));
        }

        return users.findByEmailAndRole(email, Role.ADMIN)
                .filter(admin -> passwordEncoder.matches(form.getPassword(), admin.getPasswordHash()))
                .orElseThrow(() -> new PortalException("Invalid email or password."));
    }

    private String normalize(String email) {
        return email.trim().toLowerCase();
    }
}
