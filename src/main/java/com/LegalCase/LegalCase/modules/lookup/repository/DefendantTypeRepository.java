package com.LegalCase.LegalCase.modules.lookup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.LegalCase.LegalCase.modules.lookup.domain.DefendantType;

public interface DefendantTypeRepository extends JpaRepository<DefendantType, Long> {
    @Query(value = """
            SELECT  c FROM DefendantType c
            WHERE (:arabicName IS NULL OR c.arabicName LIKE %:arabicName%)
            """)
    List<DefendantType> findAll(@Param("arabicName") String arabicName);
}
