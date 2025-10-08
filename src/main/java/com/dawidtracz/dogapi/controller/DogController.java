package com.dawidtracz.dogapi.controller;

import com.dawidtracz.dogapi.dto.DogCreateUpdateDto;
import com.dawidtracz.dogapi.dto.DogDto;
import com.dawidtracz.dogapi.dto.DogFilter;
import com.dawidtracz.dogapi.service.DogService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/dogs")
@Validated
@RequiredArgsConstructor
public class DogController {

    private final DogService dogService;

    @PostMapping
    public ResponseEntity<DogDto> create(@Valid @RequestBody DogCreateUpdateDto dto) {
        DogDto created = dogService.createDog(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public Page<DogDto> list(@ModelAttribute DogFilter filter,
                              Pageable pageable) {
        return dogService.getDogs(filter, pageable);
    }

    @GetMapping("/{id}")
    public DogDto get(@PathVariable String id) {
        return dogService.getDog(id);
    }

    @PutMapping("/{id}")
    public DogDto update(@PathVariable String id, @Valid @RequestBody DogCreateUpdateDto dto) {
        return dogService.updateDog(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        dogService.markAsDeleted(id);
    }
}
