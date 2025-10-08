package com.dawidtracz.dogapi.mapper;

import com.dawidtracz.dogapi.dto.DogCreateUpdateDto;
import com.dawidtracz.dogapi.dto.DogDto;
import com.dawidtracz.dogapi.model.Dog;
import com.dawidtracz.dogapi.model.DogStatus;
import com.dawidtracz.dogapi.model.Gender;
import com.dawidtracz.dogapi.model.LeavingReason;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class DogMapperTest {

    private final DogMapper mapper = Mappers.getMapper(DogMapper.class);

    @Test
    void toDto_mapsAllSimpleFields() {
        // given
        Dog dog = new Dog();
        dog.setId("abc-123");
        dog.setName("Rex");
        dog.setBreed("German Shepherd");
        dog.setSupplier("K9 Supplier");
        dog.setBadgeId("BADGE-001");
        dog.setGender(Gender.MALE);
        dog.setBirthDate(LocalDate.of(2020, 5, 1));
        dog.setDateAcquired(LocalDate.of(2021, 1, 1));
        dog.setCurrentStatus(DogStatus.IN_TRAINING);
        dog.setLeavingDate(LocalDate.of(2025, 12, 31));
        dog.setLeavingReason(LeavingReason.RETIRED_REHOUSED);
        dog.setKennellingCharacteristic("Calm");

        // when
        DogDto dto = mapper.toDto(dog);

        // then
        assertThat(dto.getId()).isEqualTo("abc-123");
        assertThat(dto.getName()).isEqualTo("Rex");
        assertThat(dto.getBreed()).isEqualTo("German Shepherd");
        assertThat(dto.getSupplier()).isEqualTo("K9 Supplier");
        assertThat(dto.getBadgeId()).isEqualTo("BADGE-001");
        assertThat(dto.getGender()).isEqualTo(Gender.MALE);
        assertThat(dto.getBirthDate()).isEqualTo(LocalDate.of(2020, 5, 1));
        assertThat(dto.getDateAcquired()).isEqualTo(LocalDate.of(2021, 1, 1));
        assertThat(dto.getCurrentStatus()).isEqualTo(DogStatus.IN_TRAINING);
        assertThat(dto.getLeavingDate()).isEqualTo(LocalDate.of(2025, 12, 31));
        assertThat(dto.getLeavingReason()).isEqualTo(LeavingReason.RETIRED_REHOUSED);
        assertThat(dto.getKennellingCharacteristic()).isEqualTo("Calm");
    }

    @Test
    void toModel_ignoresIdAndDeletedAndMapsOthers() {
        // given
        DogCreateUpdateDto req = DogCreateUpdateDto.builder()
                .name("Buddy")
                .breed("Beagle")
                .supplier("Supplier")
                .badgeId("BADGE-777")
                .gender(Gender.FEMALE)
                .birthDate(LocalDate.of(2021, 3, 3))
                .dateAcquired(LocalDate.of(2022, 4, 4))
                .currentStatus(DogStatus.IN_SERVICE)
                .leavingDate(LocalDate.of(2026, 6, 6))
                .leavingReason(LeavingReason.TRANSFERRED)
                .kennellingCharacteristic("Energetic")
                .build();

        // when
        Dog model = mapper.toModel(req);

        // then
        assertThat(model.getId()).isNull();
        assertThat(model.isDeleted()).isFalse();
        assertThat(model.getName()).isEqualTo("Buddy");
        assertThat(model.getBreed()).isEqualTo("Beagle");
        assertThat(model.getSupplier()).isEqualTo("Supplier");
        assertThat(model.getBadgeId()).isEqualTo("BADGE-777");
        assertThat(model.getGender()).isEqualTo(Gender.FEMALE);
        assertThat(model.getBirthDate()).isEqualTo(LocalDate.of(2021, 3, 3));
        assertThat(model.getDateAcquired()).isEqualTo(LocalDate.of(2022, 4, 4));
        assertThat(model.getCurrentStatus()).isEqualTo(DogStatus.IN_SERVICE);
        assertThat(model.getLeavingDate()).isEqualTo(LocalDate.of(2026, 6, 6));
        assertThat(model.getLeavingReason()).isEqualTo(LeavingReason.TRANSFERRED);
        assertThat(model.getKennellingCharacteristic()).isEqualTo("Energetic");
    }

    @Test
    void updateModel_updatesOnlyNonNullFieldsAndKeepsIdAndDeleted() {
        // given
        Dog model = new Dog();
        model.setId("id-1");
        model.setName("Old Name");
        model.setBreed("Old Breed");
        model.setSupplier("S1");
        model.setBadgeId("B1");
        model.setGender(Gender.MALE);
        model.setKennellingCharacteristic("Old");

        DogCreateUpdateDto update = DogCreateUpdateDto.builder()
                .name("New Name")
                .breed(null)
                .supplier("S2")
                .badgeId("B2")
                .gender(Gender.FEMALE)
                .kennellingCharacteristic("New")
                .build();

        // when
        mapper.updateModel(model, update);

        // then
        assertThat(model.getId()).isEqualTo("id-1");
        assertThat(model.isDeleted()).isFalse();
        assertThat(model.getName()).isEqualTo("New Name");
        assertThat(model.getBreed()).isEqualTo(null);
        assertThat(model.getSupplier()).isEqualTo("S2");
        assertThat(model.getBadgeId()).isEqualTo("B2");
        assertThat(model.getGender()).isEqualTo(Gender.FEMALE);
        assertThat(model.getKennellingCharacteristic()).isEqualTo("New");
    }
}
