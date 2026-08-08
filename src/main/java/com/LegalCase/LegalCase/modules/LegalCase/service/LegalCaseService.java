package com.LegalCase.LegalCase.modules.LegalCase.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.LegalCase.LegalCase.modules.LegalCase.domain.LegalCase;
import com.LegalCase.LegalCase.modules.LegalCase.dto.LegalCaseDto;
import com.LegalCase.LegalCase.modules.LegalCase.mapper.LegalCaseMapper;
import com.LegalCase.LegalCase.modules.LegalCase.repository.LegalCaseRepository;
import com.LegalCase.LegalCase.shared.exception.ResourceNotFoundException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LegalCaseService {

    private LegalCaseRepository LegalCaseRepository;
    private LegalCaseMapper LegalCaseMapper;

    public List<LegalCaseDto> getAll() {
        List<LegalCase> LegalCases = LegalCaseRepository.findAll();
        return LegalCaseMapper.toDto(LegalCases);
    }

    public LegalCaseDto getById(Long id) {
        LegalCase LegalCase = LegalCaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(LegalCase.class.getSimpleName(), id));
        return LegalCaseMapper.toDto(LegalCase);
    }

    public LegalCase getReferenceById(Long id) {
        return LegalCaseRepository.getReferenceById(id);
    }

    public LegalCaseDto save(LegalCaseDto dto) {
        LegalCase LegalCases = LegalCaseMapper.toEntity(dto);
        LegalCase savedLegalCases = LegalCaseRepository.save(LegalCases);
        return LegalCaseMapper.toDto(savedLegalCases);
    }

    public void update(Long id, LegalCaseDto dto) {
        LegalCase LegalCases = LegalCaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(LegalCase.class.getSimpleName(), id));
        LegalCase entity = LegalCaseMapper.updateEntityFromDto(dto, LegalCases);
        LegalCaseRepository.save(entity);
    }

    public void delete(Long id) {
        LegalCase LegalCase = LegalCaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(LegalCase.class.getSimpleName(), id));
        LegalCaseRepository.delete(LegalCase);
    }
}
