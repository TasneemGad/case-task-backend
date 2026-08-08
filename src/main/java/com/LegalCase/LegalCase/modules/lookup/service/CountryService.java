package com.LegalCase.LegalCase.modules.lookup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.LegalCase.LegalCase.modules.lookup.domain.Country;
import com.LegalCase.LegalCase.modules.lookup.dto.CountryDto;
import com.LegalCase.LegalCase.modules.lookup.mapper.CountryMapper;
import com.LegalCase.LegalCase.modules.lookup.repository.CountryRepository;
import com.LegalCase.LegalCase.shared.exception.ResourceNotFoundException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CountryService {
    private CountryRepository countryRepository;
    private CountryMapper countryMapper;

    public List<CountryDto> getAll(String arabicName) {
        List<Country> countries = countryRepository.findAll(arabicName);
        return countryMapper.toDto(countries);
    }

    public CountryDto getById(Long id) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Country.class.getSimpleName(), id));
        return countryMapper.toDto(country);
    }

    public Country getReferenceById(Long id) {
        return countryRepository.getReferenceById(id);
    }

    public CountryDto save(CountryDto dto) {
        Country country = countryMapper.toEntity(dto);
        Country saved = countryRepository.save(country);
        return countryMapper.toDto(saved);
    }

    public void update(Long id, CountryDto dto) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Country.class.getSimpleName(), id));
        Country entity = countryMapper.updateEntityFromDto(dto, country);
        countryRepository.save(entity);
    }

    public void delete(Long id) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Country.class.getSimpleName(), id));
        countryRepository.delete(country);
    }
}
