package com.complaintportal.model;

public enum Status {
    PENDING("Pending", "pill-pending"),
    IN_PROGRESS("In Progress", "pill-progress"),
    RESOLVED("Resolved", "pill-resolved"),
    REJECTED("Rejected", "pill-rejected");

    private final String label;
    private final String pillClass;

    Status(String label, String pillClass) {
        this.label = label;
        this.pillClass = pillClass;
    }

    public String getLabel() {
        return label;
    }

    public String getPillClass() {
        return pillClass;
    }
}
