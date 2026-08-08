package com.LegalCase.LegalCase.modules.LegalCase.dto;

import com.LegalCase.LegalCase.modules.LegalCase.domain.LegalCaseStatus;
import com.LegalCase.LegalCase.modules.lookup.domain.Court;
import com.LegalCase.LegalCase.modules.lookup.domain.DefendantType;
import com.LegalCase.LegalCase.modules.lookup.domain.LegalCaseStage;
import com.LegalCase.LegalCase.modules.lookup.domain.PlaintiffType;
import com.LegalCase.LegalCase.shared.dtos.LookupDto;
import lombok.Data;

@Data
public class LegalCaseDto extends LookupDto {
  private String legalCaseNumber;

  private Integer daysRemaining;

  private String appointmentType;

  private String defendantName;

  private String plaintiffName;

  private DefendantType defendantType;

  private PlaintiffType plaintiffType;

  private LegalCaseStage stage;

  private Court court;

  private LegalCaseStatus legalCaseStatus;
}
