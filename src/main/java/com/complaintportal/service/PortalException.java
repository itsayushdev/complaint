package com.complaintportal.service;

/** A business-rule failure whose message is safe to show to the user. */
public class PortalException extends RuntimeException {

    public PortalException(String message) {
        super(message);
    }
}
