    package com.LegalCase.LegalCase.modules.lookup.mapper;

    import org.mapstruct.Mapper;
    import org.mapstruct.NullValueCheckStrategy;

import com.LegalCase.LegalCase.modules.lookup.domain.City;
import com.LegalCase.LegalCase.modules.lookup.dto.CityDto;
import com.LegalCase.LegalCase.shared.mapper.BaseEntityMapper;

    @Mapper(componentModel = "spring",nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    public interface CityMapper extends BaseEntityMapper<City, CityDto> {
    }