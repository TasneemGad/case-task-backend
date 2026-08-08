package com.LegalCase.LegalCase.modules.lookup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.LegalCase.LegalCase.modules.lookup.domain.PlaintiffType;
import com.LegalCase.LegalCase.modules.lookup.dto.PlaintiffTypeDto;
import com.LegalCase.LegalCase.modules.lookup.mapper.PlaintiffTypeMapper;
import com.LegalCase.LegalCase.modules.lookup.repository.PlaintiffTypeRepository;
import com.LegalCase.LegalCase.shared.exception.ResourceNotFoundException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PlaintiffTypeService {
    private PlaintiffTypeRepository plaintiffTypeRepository;
    private PlaintiffTypeMapper plaintiffTypeMapper;

    public List<PlaintiffTypeDto> getAll(String arabicName) {
        List<PlaintiffType> items = plaintiffTypeRepository.findAll(arabicName);
        return plaintiffTypeMapper.toDto(items);
    }

    public PlaintiffTypeDto getById(Long id) {
        PlaintiffType item = plaintiffTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(PlaintiffType.class.getSimpleName(), id));
        return plaintiffTypeMapper.toDto(item);
    }

    public PlaintiffType getReferenceById(Long id) {
        return plaintiffTypeRepository.getReferenceById(id);
    }

    public PlaintiffTypeDto save(PlaintiffTypeDto dto) {
        PlaintiffType entity = plaintiffTypeMapper.toEntity(dto);
        PlaintiffType saved = plaintiffTypeRepository.save(entity);
        return plaintiffTypeMapper.toDto(saved);
    }

    public void update(Long id, PlaintiffTypeDto dto) {
        PlaintiffType item = plaintiffTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(PlaintiffType.class.getSimpleName(), id));
        PlaintiffType entity = plaintiffTypeMapper.updateEntityFromDto(dto, item);
        plaintiffTypeRepository.save(entity);
    }

    public void delete(Long id) {
        PlaintiffType item = plaintiffTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(PlaintiffType.class.getSimpleName(), id));
        plaintiffTypeRepository.delete(item);
    }
}
