package com.complaintportal.service;

import com.complaintportal.model.User;
import com.complaintportal.repository.ComplaintRepository;
import com.complaintportal.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository users;
    private final ComplaintRepository complaints;

    public UserService(UserRepository users, ComplaintRepository complaints) {
        this.users = users;
        this.complaints = complaints;
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return users.findAllByOrderByRoleAscFullNameAsc();
    }

    /** Deletes the user together with all complaints they filed. */
    public void delete(Long userId, Long actingAdminId) {
        if (userId.equals(actingAdminId)) {
            throw new PortalException("You cannot delete your own account.");
        }
        if (!users.existsById(userId)) {
            throw new PortalException("User not found.");
        }
        complaints.deleteByStudentId(userId);
        users.deleteById(userId);
    }
}
