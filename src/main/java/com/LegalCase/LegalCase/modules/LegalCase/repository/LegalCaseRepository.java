package com.LegalCase.LegalCase.modules.LegalCase.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LegalCase.LegalCase.modules.LegalCase.domain.LegalCase;

public interface LegalCaseRepository extends JpaRepository<LegalCase, Long> {

}

