package com.complaintportal.controller;

import com.complaintportal.dto.LoginForm;
import com.complaintportal.dto.RegisterForm;
import com.complaintportal.model.Role;
import com.complaintportal.model.User;
import com.complaintportal.security.SessionUser;
import com.complaintportal.service.AuthService;
import com.complaintportal.service.PortalException;
import com.complaintportal.web.FormErrors;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttribute;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @ModelAttribute("roles")
    public Role[] roles() {
        return Role.values();
    }

    @GetMapping("/login")
    public String loginPage(@SessionAttribute(name = SessionUser.SESSION_KEY, required = false) SessionUser user,
                            Model model) {
        if (user != null) {
            return "redirect:" + user.dashboardUrl();
        }
        model.addAttribute("form", new LoginForm());
        return "login";
    }

    @PostMapping("/login")
    public String login(@Valid @ModelAttribute("form") LoginForm form, BindingResult result,
                        HttpServletRequest request, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("error", FormErrors.first(result));
            return "login";
        }
        try {
            return signIn(request, authService.login(form));
        } catch (PortalException e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }

    @GetMapping("/register")
    public String registerPage(@SessionAttribute(name = SessionUser.SESSION_KEY, required = false) SessionUser user,
                               Model model) {
        if (user != null) {
            return "redirect:" + user.dashboardUrl();
        }
        model.addAttribute("form", new RegisterForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("form") RegisterForm form, BindingResult result,
                           HttpServletRequest request, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("error", FormErrors.first(result));
            return "register";
        }
        try {
            return signIn(request, authService.register(form));
        } catch (PortalException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    private String signIn(HttpServletRequest request, User user) {
        HttpSession session = request.getSession();
        request.changeSessionId();

        SessionUser sessionUser = SessionUser.from(user);
        session.setAttribute(SessionUser.SESSION_KEY, sessionUser);
        return "redirect:" + sessionUser.dashboardUrl();
    }
}
