package com.dawidtracz.dogapi.dto;

import com.dawidtracz.dogapi.model.DogStatus;
import com.dawidtracz.dogapi.model.Gender;
import com.dawidtracz.dogapi.model.LeavingReason;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DogDto {
    private String id;
    private String name;
    private String breed;
    private String supplier;
    private String badgeId;
    private Gender gender;
    private LocalDate birthDate;
    private LocalDate dateAcquired;
    private DogStatus currentStatus;
    private LocalDate leavingDate;
    private LeavingReason leavingReason;
    private String kennellingCharacteristic;

}
