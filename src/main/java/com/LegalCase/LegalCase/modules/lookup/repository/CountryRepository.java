package com.LegalCase.LegalCase.modules.lookup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.LegalCase.LegalCase.modules.lookup.domain.Country;


public interface CountryRepository extends JpaRepository<Country, Long> {
    @Query(value = """
            SELECT  c FROM Country c
            WHERE (:arabicName IS NULL OR c.arabicName LIKE %:arabicName%)
            """)
    List<Country> findAll(@Param("arabicName") String arabicName);
}
