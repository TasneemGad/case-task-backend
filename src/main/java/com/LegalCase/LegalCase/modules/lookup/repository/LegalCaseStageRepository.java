package com.LegalCase.LegalCase.modules.lookup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.LegalCase.LegalCase.modules.lookup.domain.LegalCaseStage;

public interface LegalCaseStageRepository extends JpaRepository<LegalCaseStage, Long> {
    @Query(value = """
            SELECT  c FROM LegalCaseStage c
            WHERE (:arabicName IS NULL OR c.arabicName LIKE %:arabicName%)
            """)
    List<LegalCaseStage> findAll(@Param("arabicName") String arabicName);
}
