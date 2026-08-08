package com.LegalCase.LegalCase.modules.lookup.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.LegalCase.LegalCase.modules.lookup.domain.LegalCaseStage;
import com.LegalCase.LegalCase.modules.lookup.dto.LegalCaseStageDto;
import com.LegalCase.LegalCase.shared.mapper.BaseEntityMapper;

@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface LegalCaseStageMapper extends BaseEntityMapper<LegalCaseStage, LegalCaseStageDto> {
}
