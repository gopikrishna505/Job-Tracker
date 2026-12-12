package com.jobtracker.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.jobtracker.dto.ApplicationRequest;
import com.jobtracker.dto.ApplicationResponse;
import com.jobtracker.entity.Application;
import com.jobtracker.entity.ApplicationStatus;
import com.jobtracker.entity.Company;
import com.jobtracker.entity.StatusHistory;
import com.jobtracker.entity.User;
import com.jobtracker.repository.ApplicationRepository;
import com.jobtracker.repository.CompanyRepository;
import com.jobtracker.repository.NoteRepository;
import com.jobtracker.repository.StatusHistoryRepository;
import com.jobtracker.repository.UserRepository;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final StatusHistoryRepository statusHistoryRepository;
    private final NoteRepository noteRepository;

    public ApplicationService(
            ApplicationRepository applicationRepository,
            CompanyRepository companyRepository,
            UserRepository userRepository,
            StatusHistoryRepository statusHistoryRepository,
            NoteRepository noteRepository) {

        this.applicationRepository = applicationRepository;
        this.companyRepository = companyRepository;
        this.userRepository = userRepository;
        this.statusHistoryRepository = statusHistoryRepository;
        this.noteRepository = noteRepository;
    }

    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }

    private Company getCompany(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Company not found"));
    }

    private Application getOwned(Long id, User user) {
        return applicationRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Application not found"));
    }

    private String clean(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private void recordHistory(Application app,
            ApplicationStatus oldStatus, ApplicationStatus newStatus) {

        StatusHistory history = new StatusHistory();
        history.setApplication(app);
        history.setOldStatus(oldStatus);
        history.setNewStatus(newStatus);
        statusHistoryRepository.save(history);
    }

    private void changeStatus(Application app, ApplicationStatus newStatus) {
        ApplicationStatus oldStatus = app.getStatus();

        if (oldStatus == newStatus) {
            return;
        }

        app.setStatus(newStatus);
        applicationRepository.save(app);
        recordHistory(app, oldStatus, newStatus);
    }

    @Transactional
    public ApplicationResponse createApplication(
            ApplicationRequest request, String email) {

        User user = getUser(email);
        Company company = getCompany(request.getCompanyId());
        String role = request.getRoleTitle().trim();

        if (applicationRepository
                .existsByUserIdAndCompanyIdAndRoleTitleAndAppliedDate(
                        user.getId(), company.getId(),
                        role, request.getAppliedDate())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "You already added this application");
        }

        ApplicationStatus status = request.getStatus() != null
                ? request.getStatus()
                : ApplicationStatus.APPLIED;

        Application application = new Application();
        application.setRoleTitle(role);
        application.setJobLink(clean(request.getJobLink()));
        application.setAppliedDate(request.getAppliedDate());
        application.setStatus(status);
        application.setCompany(company);
        application.setUser(user);

        Application saved = applicationRepository.save(application);
        recordHistory(saved, null, status);

        return new ApplicationResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> getAllApplications(String email) {
        User user = getUser(email);

        return applicationRepository
                .findByUserIdOrderByAppliedDateDescIdDesc(user.getId())
                .stream()
                .map(ApplicationResponse::new)
                .toList();
    }

    @Transactional(readOnly = true)
    public ApplicationResponse getApplicationById(Long id, String email) {
        User user = getUser(email);
        return new ApplicationResponse(getOwned(id, user));
    }

    @Transactional
    public ApplicationResponse updateApplication(
            Long id, ApplicationRequest request, String email) {

        User user = getUser(email);
        Application application = getOwned(id, user);
        Company company = getCompany(request.getCompanyId());

        application.setRoleTitle(request.getRoleTitle().trim());
        application.setJobLink(clean(request.getJobLink()));
        application.setAppliedDate(request.getAppliedDate());
        application.setCompany(company);

        if (request.getStatus() != null) {
            changeStatus(application, request.getStatus());
        }

        return new ApplicationResponse(applicationRepository.save(application));
    }

    @Transactional
    public ApplicationResponse updateStatus(
            Long id, ApplicationStatus newStatus, String email) {

        User user = getUser(email);
        Application application = getOwned(id, user);

        changeStatus(application, newStatus);

        return new ApplicationResponse(application);
    }

    @Transactional
    public void deleteApplication(Long id, String email) {
        User user = getUser(email);
        Application application = getOwned(id, user);

        noteRepository.deleteByApplicationId(application.getId());
        statusHistoryRepository.deleteByApplicationId(application.getId());
        applicationRepository.delete(application);
    }
}