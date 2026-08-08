package com.LegalCase.LegalCase.modules.lookup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.LegalCase.LegalCase.modules.lookup.domain.CourtType;

public interface CourtTypeRepository extends JpaRepository<CourtType, Long> {
    @Query(value = """
            SELECT  c FROM CourtType c
            WHERE (:arabicName IS NULL OR c.arabicName LIKE %:arabicName%)
            """)
    List<CourtType> findAll(@Param("arabicName") String arabicName);
}
