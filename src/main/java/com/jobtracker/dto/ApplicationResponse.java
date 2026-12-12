package com.jobtracker.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.jobtracker.entity.Application;
import com.jobtracker.entity.ApplicationStatus;

public class ApplicationResponse {

    private Long id;
    private String roleTitle;
    private String jobLink;
    private LocalDate appliedDate;
    private ApplicationStatus status;
    private Long companyId;
    private String companyName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ApplicationResponse(Application application) {
        this.id = application.getId();
        this.roleTitle = application.getRoleTitle();
        this.jobLink = application.getJobLink();
        this.appliedDate = application.getAppliedDate();
        this.status = application.getStatus();
        this.companyId = application.getCompany().getId();
        this.companyName = application.getCompany().getName();
        this.createdAt = application.getCreatedAt();
        this.updatedAt = application.getUpdatedAt();
    }

    public Long getId() { return id; }
    public String getRoleTitle() { return roleTitle; }
    public String getJobLink() { return jobLink; }
    public LocalDate getAppliedDate() { return appliedDate; }
    public ApplicationStatus getStatus() { return status; }
    public Long getCompanyId() { return companyId; }
    public String getCompanyName() { return companyName; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}