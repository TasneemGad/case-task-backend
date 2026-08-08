package com.LegalCase.LegalCase.modules.LegalCase.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LegalCase.LegalCase.modules.LegalCase.domain.LegalCaseStatus;

public interface LegalCaseStatusRepository extends JpaRepository<LegalCaseStatus, Long> {

}

