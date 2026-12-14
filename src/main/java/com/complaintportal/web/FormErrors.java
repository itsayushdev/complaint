package com.complaintportal.web;

import org.springframework.validation.BindingResult;

public final class FormErrors {

    private FormErrors() {
    }

    /** First validation message, shown in the page's single error line. */
    public static String first(BindingResult result) {
        return result.getAllErrors().get(0).getDefaultMessage();
    }
}
