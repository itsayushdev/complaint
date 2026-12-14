package com.complaintportal.controller;

import com.complaintportal.dto.ComplaintForm;
import com.complaintportal.model.Category;
import com.complaintportal.model.Status;
import com.complaintportal.security.SessionUser;
import com.complaintportal.service.ComplaintService;
import com.complaintportal.web.Flash;
import com.complaintportal.web.FormErrors;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/student")
public class StudentController {

    private final ComplaintService complaintService;

    public StudentController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @GetMapping("/dashboard")
    public String dashboard(@SessionAttribute(SessionUser.SESSION_KEY) SessionUser user, Model model) {
        model.addAttribute("counts", complaintService.countByStudent(user.getId()));
        model.addAttribute("recent", complaintService.findRecentByStudent(user.getId()));
        return "student/dashboard";
    }

    @GetMapping("/complaints")
    public String myComplaints(@SessionAttribute(SessionUser.SESSION_KEY) SessionUser user, Model model) {
        model.addAttribute("complaints", complaintService.findByStudent(user.getId()));
        model.addAttribute("statuses", Status.values());
        return "student/my-complaints";
    }

    @GetMapping("/complaints/new")
    public String newComplaintPage(Model model) {
        model.addAttribute("form", new ComplaintForm());
        model.addAttribute("categories", Category.values());
        return "student/add-complaint";
    }

    @PostMapping("/complaints")
    public String submit(@SessionAttribute(SessionUser.SESSION_KEY) SessionUser user,
                         @Valid @ModelAttribute("form") ComplaintForm form, BindingResult result,
                         Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("error", FormErrors.first(result));
            model.addAttribute("categories", Category.values());
            return "student/add-complaint";
        }
        complaintService.submit(user.getId(), form);
        redirect.addFlashAttribute("flashMessage", "Your complaint has been submitted.");
        return "redirect:/student/complaints";
    }

    @PostMapping("/complaints/{id}/withdraw")
    public String withdraw(@SessionAttribute(SessionUser.SESSION_KEY) SessionUser user,
                           @PathVariable Long id, RedirectAttributes redirect) {
        Flash.run(redirect, "Complaint withdrawn.", () -> complaintService.withdraw(user.getId(), id));
        return "redirect:/student/complaints";
    }
}
