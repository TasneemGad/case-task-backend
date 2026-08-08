package com.LegalCase.LegalCase.modules.lookup.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.LegalCase.LegalCase.modules.lookup.domain.Court;
import com.LegalCase.LegalCase.modules.lookup.dto.CourtDto;
import com.LegalCase.LegalCase.shared.mapper.BaseEntityMapper;

@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface CourtMapper extends BaseEntityMapper<Court, CourtDto> {
}
