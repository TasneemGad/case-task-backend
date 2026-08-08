package com.LegalCase.LegalCase.modules.lookup.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.LegalCase.LegalCase.modules.lookup.domain.City;
import com.LegalCase.LegalCase.modules.lookup.dto.CityDto;
import com.LegalCase.LegalCase.modules.lookup.mapper.CityMapper;
import com.LegalCase.LegalCase.modules.lookup.repository.CityRepository;
import com.LegalCase.LegalCase.shared.exception.ResourceNotFoundException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CityService {
    private CityRepository CityRepository;
    @Autowired
    private CityMapper CityMapper;

    public List<CityDto> getAll(String arabicName) {
        List<City> categories = CityRepository.findAll(arabicName);
        return CityMapper.toDto(categories);
    }

    public CityDto getById(Long id) {
        City City = CityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(City.class.getSimpleName(), id));
        return CityMapper.toDto(City);
    }

    public City getReferenceById(Long id) {
        return CityRepository.getReferenceById(id);
    }

    public CityDto save(CityDto dto) {
        City City = CityMapper.toEntity(dto);
        City savedCity = CityRepository.save(City);
        return CityMapper.toDto(savedCity);
    }

    public void update(Long id, CityDto dto) {
        City City = CityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(City.class.getSimpleName(), id));
        City entity = CityMapper.updateEntityFromDto(dto, City);
        CityRepository.save(entity);
    }

    public void delete(Long id) {
        City City = CityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(City.class.getSimpleName(), id));
        CityRepository.delete(City);
    }
}