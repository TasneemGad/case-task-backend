package com.LegalCase.LegalCase.modules.LegalCase.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.LegalCase.LegalCase.modules.LegalCase.domain.LegalCaseStatus;
import com.LegalCase.LegalCase.modules.LegalCase.dto.LegalCaseStatusDto;
import com.LegalCase.LegalCase.shared.mapper.BaseEntityMapper;


@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface LegalCaseStatusMapper extends BaseEntityMapper<LegalCaseStatus, LegalCaseStatusDto> {
}
