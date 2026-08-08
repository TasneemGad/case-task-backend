package com.LegalCase.LegalCase.modules.lookup.domain;

import com.LegalCase.LegalCase.shared.domain.LookupEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Court extends LookupEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "court_type_id", nullable = false)
    private CourtType courtType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;
}
