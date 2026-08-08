package com.LegalCase.LegalCase.modules.lookup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.LegalCase.LegalCase.modules.lookup.domain.Court;
import com.LegalCase.LegalCase.modules.lookup.dto.CourtDto;
import com.LegalCase.LegalCase.modules.lookup.mapper.CourtMapper;
import com.LegalCase.LegalCase.modules.lookup.repository.CourtRepository;
import com.LegalCase.LegalCase.shared.exception.ResourceNotFoundException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CourtService {
    private CourtRepository courtRepository;
    private CourtMapper courtMapper;

    public List<CourtDto> getAll(String arabicName) {
        List<Court> items = courtRepository.findAll(arabicName);
        return courtMapper.toDto(items);
    }

    public CourtDto getById(Long id) {
        Court item = courtRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Court.class.getSimpleName(), id));
        return courtMapper.toDto(item);
    }

    public Court getReferenceById(Long id) {
        return courtRepository.getReferenceById(id);
    }

    public CourtDto save(CourtDto dto) {
        Court entity = courtMapper.toEntity(dto);
        Court saved = courtRepository.save(entity);
        return courtMapper.toDto(saved);
    }

    public void update(Long id, CourtDto dto) {
        Court item = courtRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Court.class.getSimpleName(), id));
        Court entity = courtMapper.updateEntityFromDto(dto, item);
        courtRepository.save(entity);
    }

    public void delete(Long id) {
        Court item = courtRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Court.class.getSimpleName(), id));
        courtRepository.delete(item);
    }
}
