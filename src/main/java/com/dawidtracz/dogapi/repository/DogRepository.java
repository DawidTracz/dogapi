package com.dawidtracz.dogapi.repository;

import com.dawidtracz.dogapi.model.Dog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface DogRepository extends JpaRepository<Dog, String>, JpaSpecificationExecutor<Dog> {

}
