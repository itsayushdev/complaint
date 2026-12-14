package com.complaintportal.repository;

import com.complaintportal.model.Role;
import com.complaintportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmailAndRole(String email, Role role);

    boolean existsByEmail(String email);

    List<User> findAllByOrderByRoleAscFullNameAsc();
}
