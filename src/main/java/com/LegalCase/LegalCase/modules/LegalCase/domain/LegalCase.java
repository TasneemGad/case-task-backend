package com.LegalCase.LegalCase.modules.LegalCase.domain;

import com.LegalCase.LegalCase.modules.lookup.domain.Court;
import com.LegalCase.LegalCase.modules.lookup.domain.DefendantType;
import com.LegalCase.LegalCase.modules.lookup.domain.LegalCaseStage;
import com.LegalCase.LegalCase.modules.lookup.domain.PlaintiffType;
import com.LegalCase.LegalCase.shared.domain.LookupEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class LegalCase extends LookupEntity {
  @Column(
    name = "legal_case_number",
    nullable = false,
    unique = true,
    updatable = false
  )
  private String legalCaseNumber;

  @Column(name = "days_remaining")
  private Integer daysRemaining;

  @Column(name = "appointment_type")
  private String appointmentType;

  @Column(name = "defendant_name")
  private String defendantName;

  @Column(name = "plaintiff_name")
  private String plaintiffName;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "defendant_type_id", nullable = false)
  private DefendantType defendantType;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "plaintiff_type_id", nullable = false)
  private PlaintiffType plaintiffType;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "stage_id", nullable = false)
  private LegalCaseStage stage;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "court_id", nullable = false)
  private Court court;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "status_id", nullable = false)
  private LegalCaseStatus legalCaseStatus;
}
