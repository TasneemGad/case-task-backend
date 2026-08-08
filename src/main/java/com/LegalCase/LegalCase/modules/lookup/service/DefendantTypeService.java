package com.LegalCase.LegalCase.modules.lookup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.LegalCase.LegalCase.modules.lookup.domain.DefendantType;
import com.LegalCase.LegalCase.modules.lookup.dto.DefendantTypeDto;
import com.LegalCase.LegalCase.modules.lookup.mapper.DefendantTypeMapper;
import com.LegalCase.LegalCase.modules.lookup.repository.DefendantTypeRepository;
import com.LegalCase.LegalCase.shared.exception.ResourceNotFoundException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DefendantTypeService {
    private DefendantTypeRepository defendantTypeRepository;
    private DefendantTypeMapper defendantTypeMapper;

    public List<DefendantTypeDto> getAll(String arabicName) {
        List<DefendantType> items = defendantTypeRepository.findAll(arabicName);
        return defendantTypeMapper.toDto(items);
    }

    public DefendantTypeDto getById(Long id) {
        DefendantType item = defendantTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(DefendantType.class.getSimpleName(), id));
        return defendantTypeMapper.toDto(item);
    }

    public DefendantType getReferenceById(Long id) {
        return defendantTypeRepository.getReferenceById(id);
    }

    public DefendantTypeDto save(DefendantTypeDto dto) {
        DefendantType entity = defendantTypeMapper.toEntity(dto);
        DefendantType saved = defendantTypeRepository.save(entity);
        return defendantTypeMapper.toDto(saved);
    }

    public void update(Long id, DefendantTypeDto dto) {
        DefendantType item = defendantTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(DefendantType.class.getSimpleName(), id));
        DefendantType entity = defendantTypeMapper.updateEntityFromDto(dto, item);
        defendantTypeRepository.save(entity);
    }

    public void delete(Long id) {
        DefendantType item = defendantTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(DefendantType.class.getSimpleName(), id));
        defendantTypeRepository.delete(item);
    }
}
