package com.jobtracker.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.jobtracker.dto.ApplicationRequest;
import com.jobtracker.dto.ApplicationResponse;
import com.jobtracker.dto.StatusUpdateRequest;
import com.jobtracker.service.ApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApplicationResponse createApplication(
            @Valid @RequestBody ApplicationRequest request,
            Authentication authentication) {

        return applicationService.createApplication(
                request, authentication.getName());
    }

    @GetMapping
    public List<ApplicationResponse> getAllApplications(
            Authentication authentication) {

        return applicationService.getAllApplications(
                authentication.getName());
    }

    @GetMapping("/{id}")
    public ApplicationResponse getApplicationById(
            @PathVariable Long id,
            Authentication authentication) {

        return applicationService.getApplicationById(
                id, authentication.getName());
    }

    @PutMapping("/{id}")
    public ApplicationResponse updateApplication(
            @PathVariable Long id,
            @Valid @RequestBody ApplicationRequest request,
            Authentication authentication) {

        return applicationService.updateApplication(
                id, request, authentication.getName());
    }

    @PutMapping("/{id}/status")
    public ApplicationResponse updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody StatusUpdateRequest request,
            Authentication authentication) {

        return applicationService.updateStatus(
                id, request.getStatus(), authentication.getName());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteApplication(
            @PathVariable Long id,
            Authentication authentication) {

        applicationService.deleteApplication(
                id, authentication.getName());
    }
}