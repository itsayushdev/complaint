package com.complaintportal.security;

import com.complaintportal.model.Role;
import com.complaintportal.model.User;

import java.io.Serializable;

/** The logged-in user as stored in the HTTP session. */
public class SessionUser implements Serializable {

    public static final String SESSION_KEY = "sessionUser";

    private final Long id;
    private final String name;
    private final Role role;

    public SessionUser(Long id, String name, Role role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    public static SessionUser from(User user) {
        return new SessionUser(user.getId(), user.getFullName(), user.getRole());
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Role getRole() {
        return role;
    }

    public String dashboardUrl() {
        return role == Role.ADMIN ? "/admin/dashboard" : "/student/dashboard";
    }
}
