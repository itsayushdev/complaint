package com.complaintportal.dto;

public class StatusCounts {

    private final long total;
    private final long pending;
    private final long inProgress;
    private final long resolved;

    public StatusCounts(long total, long pending, long inProgress, long resolved) {
        this.total = total;
        this.pending = pending;
        this.inProgress = inProgress;
        this.resolved = resolved;
    }

    public long getTotal() {
        return total;
    }

    public long getPending() {
        return pending;
    }

    public long getInProgress() {
        return inProgress;
    }

    public long getResolved() {
        return resolved;
    }
}
