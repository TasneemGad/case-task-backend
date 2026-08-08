package com.LegalCase.LegalCase.modules.LegalCase.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.LegalCase.LegalCase.modules.LegalCase.domain.LegalCaseStatus;
import com.LegalCase.LegalCase.modules.LegalCase.dto.LegalCaseStatusDto;
import com.LegalCase.LegalCase.modules.LegalCase.mapper.LegalCaseStatusMapper;
import com.LegalCase.LegalCase.modules.LegalCase.repository.LegalCaseStatusRepository;
import com.LegalCase.LegalCase.shared.exception.ResourceNotFoundException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LegalCaseStatusService {

    private LegalCaseStatusRepository LegalCaseStatusRepository;
    private LegalCaseStatusMapper LegalCaseStatusMapper;

    public List<LegalCaseStatusDto> getAll() {
        List<LegalCaseStatus> LegalCaseStatus = LegalCaseStatusRepository.findAll();
        return LegalCaseStatusMapper.toDto(LegalCaseStatus);
    }

    public LegalCaseStatusDto getById(Long id) {
        LegalCaseStatus LegalCaseStatus = LegalCaseStatusRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(LegalCaseStatus.class.getSimpleName(), id.toString()));
        return LegalCaseStatusMapper.toDto(LegalCaseStatus);
    }

    public LegalCaseStatus getReferenceById(Long id) {
        return LegalCaseStatusRepository.getReferenceById(id);
    }
}
