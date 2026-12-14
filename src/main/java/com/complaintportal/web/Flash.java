package com.complaintportal.web;

import com.complaintportal.service.PortalException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Runs an action and stores its outcome as a one-time message for the next page. */
public final class Flash {

    private Flash() {
    }

    public static void run(RedirectAttributes redirect, String successMessage, Runnable action) {
        try {
            action.run();
            redirect.addFlashAttribute("flashMessage", successMessage);
        } catch (PortalException e) {
            redirect.addFlashAttribute("flashError", e.getMessage());
        }
    }

    public static void error(RedirectAttributes redirect, String message) {
        redirect.addFlashAttribute("flashError", message);
    }
}
