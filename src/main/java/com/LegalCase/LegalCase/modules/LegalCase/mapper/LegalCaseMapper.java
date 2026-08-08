package com.LegalCase.LegalCase.modules.LegalCase.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.LegalCase.LegalCase.modules.LegalCase.domain.LegalCase;
import com.LegalCase.LegalCase.modules.LegalCase.dto.LegalCaseDto;
import com.LegalCase.LegalCase.shared.mapper.BaseEntityMapper;


@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface LegalCaseMapper extends BaseEntityMapper<LegalCase, LegalCaseDto> {
}
