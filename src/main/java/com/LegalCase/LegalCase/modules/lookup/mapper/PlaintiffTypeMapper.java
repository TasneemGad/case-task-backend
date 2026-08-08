package com.LegalCase.LegalCase.modules.lookup.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.LegalCase.LegalCase.modules.lookup.domain.PlaintiffType;
import com.LegalCase.LegalCase.modules.lookup.dto.PlaintiffTypeDto;
import com.LegalCase.LegalCase.shared.mapper.BaseEntityMapper;

@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface PlaintiffTypeMapper extends BaseEntityMapper<PlaintiffType, PlaintiffTypeDto> {
}
