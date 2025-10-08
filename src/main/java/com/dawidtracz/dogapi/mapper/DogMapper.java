package com.dawidtracz.dogapi.mapper;

import com.dawidtracz.dogapi.dto.DogCreateUpdateDto;
import com.dawidtracz.dogapi.dto.DogDto;
import com.dawidtracz.dogapi.model.Dog;
import org.mapstruct.*;

@Mapper
public interface DogMapper {

    DogDto toDto(Dog model);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    Dog toModel(DogCreateUpdateDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    void updateModel(@MappingTarget Dog model, DogCreateUpdateDto dto);
}
