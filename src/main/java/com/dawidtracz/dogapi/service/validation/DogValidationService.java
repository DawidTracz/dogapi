package com.dawidtracz.dogapi.service.validation;

import com.dawidtracz.dogapi.dto.DogCreateUpdateDto;
import com.dawidtracz.dogapi.exception.ValidationException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DogValidationService {

    public void validateDogDto(DogCreateUpdateDto dto) {
        LocalDate acquired = dto.getDateAcquired();
        LocalDate leaving = dto.getLeavingDate();
        if (acquired != null && leaving != null && leaving.isBefore(acquired)) {
            throw new ValidationException("leavingDate cannot be before dateAcquired");
        }
    }
}