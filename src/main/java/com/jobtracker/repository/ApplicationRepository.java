package com.jobtracker.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jobtracker.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    @EntityGraph(attributePaths = "company")
    List<Application> findByUserIdOrderByAppliedDateDescIdDesc(Long userId);

    @EntityGraph(attributePaths = "company")
    Optional<Application> findByIdAndUserId(Long id, Long userId);

    boolean existsByUserIdAndCompanyIdAndRoleTitleAndAppliedDate(
            Long userId, Long companyId, String roleTitle, LocalDate appliedDate);
}