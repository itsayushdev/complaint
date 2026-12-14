package com.complaintportal.dto;

import com.complaintportal.model.Status;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ComplaintUpdateForm {

    @NotNull(message = "Please select a status.")
    private Status status;

    @Size(max = 200, message = "Remark can be at most 200 characters.")
    private String remark;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
