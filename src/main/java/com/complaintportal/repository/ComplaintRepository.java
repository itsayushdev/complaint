package com.complaintportal.repository;

import com.complaintportal.model.Category;
import com.complaintportal.model.Complaint;
import com.complaintportal.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    List<Complaint> findAllByOrderByCreatedAtDesc();

    List<Complaint> findTop3ByOrderByCreatedAtDesc();

    List<Complaint> findByStudentIdOrderByCreatedAtDesc(Long studentId);

    List<Complaint> findTop3ByStudentIdOrderByCreatedAtDesc(Long studentId);

    void deleteByStudentId(Long studentId);

    long countByStatus(Status status);

    long countByCategory(Category category);

    long countByStudentId(Long studentId);

    long countByStudentIdAndStatus(Long studentId, Status status);
}
