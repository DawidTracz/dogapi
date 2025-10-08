package com.dawidtracz.dogapi.service.validation;

import com.dawidtracz.dogapi.dto.DogCreateUpdateDto;
import com.dawidtracz.dogapi.exception.ValidationException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DogValidationServiceTest {

    private final DogValidationService service = new DogValidationService();

    @Test
    void validateDogDto_allowsNullDates() {
        // given
        DogCreateUpdateDto dto1 = DogCreateUpdateDto.builder()
                .name("Rex")
                .breed("German Shepherd")
                .build();
        // when/then
        assertThatCode(() -> service.validateDogDto(dto1)).doesNotThrowAnyException();
    }

    @Test
    void validateDogDto_allowsLeavingEqualOrAfterAcquired() {
        // given
        DogCreateUpdateDto equal = DogCreateUpdateDto.builder()
                .name("Rex")
                .breed("German Shepherd")
                .dateAcquired(LocalDate.of(2024, 1, 10))
                .leavingDate(LocalDate.of(2024, 1, 10))
                .build();
        // when/then
        assertThatCode(() -> service.validateDogDto(equal)).doesNotThrowAnyException();
    }

    @Test
    void validateDogDto_throwsWhenLeavingBeforeAcquired() {
        // given
        DogCreateUpdateDto dto = DogCreateUpdateDto.builder()
                .name("Rex")
                .breed("German Shepherd")
                .dateAcquired(LocalDate.of(2024, 1, 10))
                .leavingDate(LocalDate.of(2024, 1, 9))
                .build();

        // when/then
        assertThatThrownBy(() -> service.validateDogDto(dto))
                .isInstanceOf(ValidationException.class)
                .hasMessage("leavingDate cannot be before dateAcquired");
    }
}
