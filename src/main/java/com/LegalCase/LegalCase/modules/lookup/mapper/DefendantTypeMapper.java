package com.LegalCase.LegalCase.modules.lookup.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.LegalCase.LegalCase.modules.lookup.domain.DefendantType;
import com.LegalCase.LegalCase.modules.lookup.dto.DefendantTypeDto;
import com.LegalCase.LegalCase.shared.mapper.BaseEntityMapper;

@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface DefendantTypeMapper extends BaseEntityMapper<DefendantType, DefendantTypeDto> {
}
