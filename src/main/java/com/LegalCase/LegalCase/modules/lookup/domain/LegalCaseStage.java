package com.LegalCase.LegalCase.modules.lookup.domain;

import com.LegalCase.LegalCase.shared.domain.LookupEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "legal_case_stage")
public class LegalCaseStage extends LookupEntity {
}
