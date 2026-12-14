package com.complaintportal.controller;

import com.complaintportal.dto.ComplaintUpdateForm;
import com.complaintportal.model.Category;
import com.complaintportal.model.Role;
import com.complaintportal.model.Status;
import com.complaintportal.security.SessionUser;
import com.complaintportal.service.ComplaintService;
import com.complaintportal.service.UserService;
import com.complaintportal.web.Flash;
import com.complaintportal.web.FormErrors;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ComplaintService complaintService;
    private final UserService userService;

    public AdminController(ComplaintService complaintService, UserService userService) {
        this.complaintService = complaintService;
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("counts", complaintService.countAll());
        model.addAttribute("categoryCounts", complaintService.countByCategory());
        model.addAttribute("recent", complaintService.findRecent());
        return "admin/dashboard";
    }

    @GetMapping("/complaints")
    public String manageComplaints(Model model) {
        model.addAttribute("complaints", complaintService.findAll());
        model.addAttribute("categories", Category.values());
        model.addAttribute("statuses", Status.values());
        return "admin/manage-complaints";
    }

    @PostMapping("/complaints/{id}")
    public String updateComplaint(@PathVariable Long id, @Valid ComplaintUpdateForm form,
                                  BindingResult result, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            Flash.error(redirect, FormErrors.first(result));
        } else {
            Flash.run(redirect, "Complaint updated.", () -> complaintService.update(id, form));
        }
        return "redirect:/admin/complaints";
    }

    @PostMapping("/complaints/{id}/delete")
    public String deleteComplaint(@PathVariable Long id, RedirectAttributes redirect) {
        Flash.run(redirect, "Complaint deleted.", () -> complaintService.delete(id));
        return "redirect:/admin/complaints";
    }

    @GetMapping("/users")
    public String manageUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        model.addAttribute("roles", Role.values());
        return "admin/manage-users";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@SessionAttribute(SessionUser.SESSION_KEY) SessionUser admin,
                             @PathVariable Long id, RedirectAttributes redirect) {
        Flash.run(redirect, "User deleted.", () -> userService.delete(id, admin.getId()));
        return "redirect:/admin/users";
    }
}
