package com.complaintportal.service;

import com.complaintportal.dto.ComplaintForm;
import com.complaintportal.dto.ComplaintUpdateForm;
import com.complaintportal.dto.StatusCounts;
import com.complaintportal.model.Category;
import com.complaintportal.model.Complaint;
import com.complaintportal.model.Status;
import com.complaintportal.repository.ComplaintRepository;
import com.complaintportal.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class ComplaintService {

    private final ComplaintRepository complaints;
    private final UserRepository users;

    public ComplaintService(ComplaintRepository complaints, UserRepository users) {
        this.complaints = complaints;
        this.users = users;
    }

    public void submit(Long studentId, ComplaintForm form) {
        complaints.save(new Complaint(
                users.getReferenceById(studentId),
                form.getCategory(),
                form.getTitle().trim(),
                form.getDescription().trim()));
    }

    /** Admin: change a complaint's status and remark. */
    public void update(Long complaintId, ComplaintUpdateForm form) {
        String remark = form.getRemark() == null ? "" : form.getRemark().trim();
        if (form.getStatus() == Status.REJECTED && remark.isEmpty()) {
            throw new PortalException("Please write a remark for rejecting.");
        }
        findOrThrow(complaintId).update(form.getStatus(), remark.isEmpty() ? null : remark);
    }

    /** Admin: delete any complaint. */
    public void delete(Long complaintId) {
        complaints.delete(findOrThrow(complaintId));
    }

    /** Student: withdraw one of their own complaints, as long as nobody has acted on it yet. */
    public void withdraw(Long studentId, Long complaintId) {
        Complaint complaint = findOrThrow(complaintId);
        if (!complaint.getStudent().getId().equals(studentId)) {
            throw new PortalException("Complaint not found.");
        }
        if (!complaint.isPending()) {
            throw new PortalException("Only pending complaints can be withdrawn.");
        }
        complaints.delete(complaint);
    }

    @Transactional(readOnly = true)
    public List<Complaint> findAll() {
        return complaints.findAllByOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public List<Complaint> findRecent() {
        return complaints.findTop3ByOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public List<Complaint> findByStudent(Long studentId) {
        return complaints.findByStudentIdOrderByCreatedAtDesc(studentId);
    }

    @Transactional(readOnly = true)
    public List<Complaint> findRecentByStudent(Long studentId) {
        return complaints.findTop3ByStudentIdOrderByCreatedAtDesc(studentId);
    }

    @Transactional(readOnly = true)
    public StatusCounts countAll() {
        return new StatusCounts(
                complaints.count(),
                complaints.countByStatus(Status.PENDING),
                complaints.countByStatus(Status.IN_PROGRESS),
                complaints.countByStatus(Status.RESOLVED));
    }

    @Transactional(readOnly = true)
    public StatusCounts countByStudent(Long studentId) {
        return new StatusCounts(
                complaints.countByStudentId(studentId),
                complaints.countByStudentIdAndStatus(studentId, Status.PENDING),
                complaints.countByStudentIdAndStatus(studentId, Status.IN_PROGRESS),
                complaints.countByStudentIdAndStatus(studentId, Status.RESOLVED));
    }

    @Transactional(readOnly = true)
    public Map<Category, Long> countByCategory() {
        Map<Category, Long> counts = new EnumMap<>(Category.class);
        for (Category category : Category.values()) {
            counts.put(category, complaints.countByCategory(category));
        }
        return counts;
    }

    private Complaint findOrThrow(Long complaintId) {
        return complaints.findById(complaintId)
                .orElseThrow(() -> new PortalException("Complaint not found."));
    }
}
