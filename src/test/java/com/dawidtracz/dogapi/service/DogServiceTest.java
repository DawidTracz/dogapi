package com.dawidtracz.dogapi.service;

import com.dawidtracz.dogapi.dto.DogCreateUpdateDto;
import com.dawidtracz.dogapi.dto.DogDto;
import com.dawidtracz.dogapi.dto.DogFilter;
import com.dawidtracz.dogapi.mapper.DogMapper;
import com.dawidtracz.dogapi.model.Dog;
import com.dawidtracz.dogapi.repository.DogRepository;
import com.dawidtracz.dogapi.service.validation.DogValidationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DogServiceTest {

    @Mock
    private DogRepository repository;

    @Mock
    private DogMapper mapper;

    @Mock
    private DogValidationService validation;

    @InjectMocks
    private DogService service;

    @Test
    void createDog_returnsDto() {
        // given
        DogCreateUpdateDto request = DogCreateUpdateDto.builder()
                .name("Rex")
                .breed("German Shepherd")
                .build();

        Dog dog = new Dog();
        dog.setName("Rex");
        dog.setBreed("German Shepherd");

        DogDto expected = DogDto.builder()
                .name("Rex")
                .breed("German Shepherd")
                .build();

        doNothing().when(validation).validateDogDto(request);
        when(mapper.toModel(request)).thenReturn(dog);
        when(repository.save(dog)).thenReturn(dog);
        when(mapper.toDto(dog)).thenReturn(expected);

        // when
        DogDto result = service.createDog(request);

        // then
        assertThat(result.getName()).isEqualTo("Rex");
        verify(validation).validateDogDto(request);
        verify(mapper).toModel(request);
        verify(repository).save(dog);
        verify(mapper).toDto(dog);
    }

    @Test
    void getDogs_returnsProperDog() {
        // given
        DogFilter filter = DogFilter.builder().breed("German Shepherd").build();

        Dog entity = new Dog();
        entity.setId("123");
        entity.setName("Rex");
        entity.setBreed("German Shepherd");

        Page<Dog> entities = new PageImpl<>(List.of(entity), Pageable.unpaged(), 1);
        DogDto dto = DogDto.builder().id("123").name("Rex").breed("German Shepherd").build();

        when(repository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(entities);
        when(mapper.toDto(entity)).thenReturn(dto);

        // when
        Page<DogDto> result = service.getDogs(filter, Pageable.unpaged());

        // then
        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getId()).isEqualTo("123");
        verify(repository).findAll(any(Specification.class), any(Pageable.class));
        verify(mapper).toDto(entity);
    }

    @Test
    void getDog_returnsDto() {
        // given
        Dog dog = new Dog();
        dog.setId("abc");
        dog.setName("Buddy");
        dog.setBreed("Beagle");

        DogDto dto = DogDto.builder()
                .id("abc")
                .name("Buddy")
                .breed("Beagle").build();

        when(repository.findById("abc")).thenReturn(Optional.of(dog));
        when(mapper.toDto(dog)).thenReturn(dto);

        // when
        DogDto result = service.getDog("abc");

        // then
        assertThat(result.getName()).isEqualTo("Buddy");
        verify(repository).findById("abc");
        verify(mapper).toDto(dog);
    }

    @Test
    void updateDog_returnsUpdatedDto() {
        // given
        DogCreateUpdateDto request = DogCreateUpdateDto.builder()
                .name("Buddy Updated")
                .breed("Beagle")
                .build();

        Dog existing = new Dog();
        existing.setId("abc");
        existing.setName("Buddy");
        existing.setBreed("Beagle");

        DogDto expected = DogDto.builder()
                .id("abc")
                .name("Buddy Updated")
                .breed("Beagle").build();

        when(repository.findById("abc")).thenReturn(Optional.of(existing));
        doNothing().when(validation).validateDogDto(request);
        when(repository.save(existing)).thenReturn(existing);
        when(mapper.toDto(existing)).thenReturn(expected);

        // when
        DogDto result = service.updateDog("abc", request);

        // then
        assertThat(result.getName()).isEqualTo("Buddy Updated");
        verify(repository).findById("abc");
        verify(validation).validateDogDto(request);
        verify(mapper).updateModel(existing, request);
        verify(repository).save(existing);
        verify(mapper).toDto(existing);
    }

    @Test
    void markAsDeleted_softRemovesEntity() {
        // given
        Dog existing = new Dog();
        existing.setId("del-1");
        existing.setName("ToDelete");
        existing.setBreed("Any");

        when(repository.findById("del-1")).thenReturn(Optional.of(existing));
        doNothing().when(repository).delete(existing);

        // when
        service.markAsDeleted("del-1");

        // then
        verify(repository).findById("del-1");
        verify(repository).delete(existing);
    }
}
