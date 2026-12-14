package com.complaintportal.dto;

import com.complaintportal.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ComplaintForm {

    @NotNull(message = "Please select a category.")
    private Category category;

    @NotBlank(message = "Please enter a title.")
    @Size(min = 5, max = 100, message = "Title must be at least 5 characters.")
    private String title;

    @NotBlank(message = "Please describe your problem.")
    @Size(min = 20, max = 500, message = "Description must be at least 20 characters.")
    private String description;

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
