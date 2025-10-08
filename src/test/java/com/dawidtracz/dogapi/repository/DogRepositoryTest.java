package com.dawidtracz.dogapi.repository;

import com.dawidtracz.dogapi.model.Dog;
import com.dawidtracz.dogapi.model.Gender;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class DogRepositoryTest {

    @Autowired
    private DogRepository repository;

    private Dog newDog(String name, String badgeId) {
        Dog d = new Dog();
        d.setName(name);
        d.setBreed("German Shepherd");
        d.setBadgeId(badgeId);
        d.setGender(Gender.MALE);
        return d;
    }

    @Test
    void saveAndFindByIdAndDeletedFalse_returnsEntity() {
        // given
        Dog toSave = newDog("Rex", "BADGE-001");

        // when
        Dog saved = repository.save(toSave);
        Optional<Dog> found = repository.findById(saved.getId());

        // then
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Rex");
    }

    @Test
    void softDelete_preventsFind() {
        // given
        Dog dog = repository.save(newDog("Max", "BADGE-DEL"));

        // when
        repository.delete(dog);
        Optional<Dog> afterDelete = repository.findById(dog.getId());

        // then
        assertThat(afterDelete).isNotPresent();
    }
}
