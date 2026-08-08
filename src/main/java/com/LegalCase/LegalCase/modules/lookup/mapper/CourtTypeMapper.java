package com.LegalCase.LegalCase.modules.lookup.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.LegalCase.LegalCase.modules.lookup.domain.CourtType;
import com.LegalCase.LegalCase.modules.lookup.dto.CourtTypeDto;
import com.LegalCase.LegalCase.shared.mapper.BaseEntityMapper;

@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface CourtTypeMapper extends BaseEntityMapper<CourtType, CourtTypeDto> {
}
