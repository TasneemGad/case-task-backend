package com.LegalCase.LegalCase.modules.lookup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.LegalCase.LegalCase.modules.lookup.domain.LegalCaseStage;
import com.LegalCase.LegalCase.modules.lookup.dto.LegalCaseStageDto;
import com.LegalCase.LegalCase.modules.lookup.mapper.LegalCaseStageMapper;
import com.LegalCase.LegalCase.modules.lookup.repository.LegalCaseStageRepository;
import com.LegalCase.LegalCase.shared.exception.ResourceNotFoundException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LegalCaseStageService {
    private LegalCaseStageRepository legalCaseStageRepository;
    private LegalCaseStageMapper legalCaseStageMapper;

    public List<LegalCaseStageDto> getAll(String arabicName) {
        List<LegalCaseStage> items = legalCaseStageRepository.findAll(arabicName);
        return legalCaseStageMapper.toDto(items);
    }

    public LegalCaseStageDto getById(Long id) {
        LegalCaseStage item = legalCaseStageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(LegalCaseStage.class.getSimpleName(), id));
        return legalCaseStageMapper.toDto(item);
    }

    public LegalCaseStage getReferenceById(Long id) {
        return legalCaseStageRepository.getReferenceById(id);
    }

    public LegalCaseStageDto save(LegalCaseStageDto dto) {
        LegalCaseStage entity = legalCaseStageMapper.toEntity(dto);
        LegalCaseStage saved = legalCaseStageRepository.save(entity);
        return legalCaseStageMapper.toDto(saved);
    }

    public void update(Long id, LegalCaseStageDto dto) {
        LegalCaseStage item = legalCaseStageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(LegalCaseStage.class.getSimpleName(), id));
        LegalCaseStage entity = legalCaseStageMapper.updateEntityFromDto(dto, item);
        legalCaseStageRepository.save(entity);
    }

    public void delete(Long id) {
        LegalCaseStage item = legalCaseStageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(LegalCaseStage.class.getSimpleName(), id));
        legalCaseStageRepository.delete(item);
    }
}
