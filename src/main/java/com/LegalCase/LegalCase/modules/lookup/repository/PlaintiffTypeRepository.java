package com.LegalCase.LegalCase.modules.lookup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.LegalCase.LegalCase.modules.lookup.domain.PlaintiffType;

public interface PlaintiffTypeRepository extends JpaRepository<PlaintiffType, Long> {
    @Query(value = """
            SELECT  c FROM PlaintiffType c
            WHERE (:arabicName IS NULL OR c.arabicName LIKE %:arabicName%)
            """)
    List<PlaintiffType> findAll(@Param("arabicName") String arabicName);
}
