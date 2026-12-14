package com.complaintportal.web;

import com.complaintportal.security.SessionUser;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.SessionAttribute;

/** Makes the logged-in user available to every template as "currentUser". */
@ControllerAdvice
public class CurrentUserAdvice {

    @ModelAttribute("currentUser")
    public SessionUser currentUser(
            @SessionAttribute(name = SessionUser.SESSION_KEY, required = false) SessionUser user) {
        return user;
    }
}
