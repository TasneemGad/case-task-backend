package com.LegalCase.LegalCase.modules.lookup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.LegalCase.LegalCase.modules.lookup.domain.Court;

public interface CourtRepository extends JpaRepository<Court, Long> {
    @Query(value = """
            SELECT  c FROM Court c
            WHERE (:arabicName IS NULL OR c.arabicName LIKE %:arabicName%)
            """)
    List<Court> findAll(@Param("arabicName") String arabicName);
}
