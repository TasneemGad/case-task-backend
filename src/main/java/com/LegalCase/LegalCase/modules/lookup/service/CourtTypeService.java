package com.LegalCase.LegalCase.modules.lookup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.LegalCase.LegalCase.modules.lookup.domain.CourtType;
import com.LegalCase.LegalCase.modules.lookup.dto.CourtTypeDto;
import com.LegalCase.LegalCase.modules.lookup.mapper.CourtTypeMapper;
import com.LegalCase.LegalCase.modules.lookup.repository.CourtTypeRepository;
import com.LegalCase.LegalCase.shared.exception.ResourceNotFoundException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CourtTypeService {
    private CourtTypeRepository courtTypeRepository;
    private CourtTypeMapper courtTypeMapper;

    public List<CourtTypeDto> getAll(String arabicName) {
        List<CourtType> items = courtTypeRepository.findAll(arabicName);
        return courtTypeMapper.toDto(items);
    }

    public CourtTypeDto getById(Long id) {
        CourtType item = courtTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(CourtType.class.getSimpleName(), id));
        return courtTypeMapper.toDto(item);
    }

    public CourtType getReferenceById(Long id) {
        return courtTypeRepository.getReferenceById(id);
    }

    public CourtTypeDto save(CourtTypeDto dto) {
        CourtType entity = courtTypeMapper.toEntity(dto);
        CourtType saved = courtTypeRepository.save(entity);
        return courtTypeMapper.toDto(saved);
    }

    public void update(Long id, CourtTypeDto dto) {
        CourtType item = courtTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(CourtType.class.getSimpleName(), id));
        CourtType entity = courtTypeMapper.updateEntityFromDto(dto, item);
        courtTypeRepository.save(entity);
    }

    public void delete(Long id) {
        CourtType item = courtTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(CourtType.class.getSimpleName(), id));
        courtTypeRepository.delete(item);
    }
}
