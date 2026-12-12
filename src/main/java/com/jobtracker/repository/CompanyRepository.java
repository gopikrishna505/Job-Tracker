package com.jobtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobtracker.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}