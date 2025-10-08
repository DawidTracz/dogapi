package com.dawidtracz.dogapi.service;

import com.dawidtracz.dogapi.dto.DogCreateUpdateDto;
import com.dawidtracz.dogapi.dto.DogDto;
import com.dawidtracz.dogapi.dto.DogFilter;
import com.dawidtracz.dogapi.exception.NotFoundException;
import com.dawidtracz.dogapi.mapper.DogMapper;
import com.dawidtracz.dogapi.model.Dog;
import com.dawidtracz.dogapi.repository.DogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.dawidtracz.dogapi.repository.DogSpecifications;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dawidtracz.dogapi.service.validation.DogValidationService;

@Service
@Transactional
@RequiredArgsConstructor
public class DogService {

    private final DogRepository repository;
    private final DogMapper mapper;
    private final DogValidationService validation;

    public DogDto createDog(DogCreateUpdateDto dto) {
        validation.validateDogDto(dto);
        Dog entity = mapper.toModel(dto);
        Dog saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public Page<DogDto> getDogs(DogFilter filter, Pageable pageable) {
        return repository.findAll(DogSpecifications.build(filter), pageable)
                .map(mapper::toDto);
    }

    @Transactional(readOnly = true)
    public DogDto getDog(String id) {
        Dog dog = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Dog not found: " + id));
        return mapper.toDto(dog);
    }

    public DogDto updateDog(String id, DogCreateUpdateDto dto) {
        Dog dog = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Dog not found: " + id));
        validation.validateDogDto(dto);
        mapper.updateModel(dog, dto);
        Dog saved = repository.save(dog);
        return mapper.toDto(saved);
    }

    public void markAsDeleted(String id) {
        Dog dog = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Dog not found: " + id));
        repository.delete(dog);
    }
}
