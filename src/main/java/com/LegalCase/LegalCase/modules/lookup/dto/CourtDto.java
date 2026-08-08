package com.LegalCase.LegalCase.modules.lookup.dto;

import com.LegalCase.LegalCase.shared.dtos.LookupDto;
import com.LegalCase.LegalCase.modules.lookup.domain.CourtType;
import com.LegalCase.LegalCase.modules.lookup.domain.City;

import lombok.Data;

@Data
public class CourtDto extends LookupDto {
    private CourtType courtType;
    private City city;
}
