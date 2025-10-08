package com.dawidtracz.dogapi.repository;

import com.dawidtracz.dogapi.dto.DogFilter;
import com.dawidtracz.dogapi.model.Dog;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.jpa.domain.Specification;

import lombok.experimental.UtilityClass;

@UtilityClass
public class DogSpecifications {

    public static Specification<Dog> build(DogFilter filter) {
        Specification<Dog> spec = (root, query, cb) -> cb.conjunction();
        if (filter == null) {
            return spec;
        }
        if (StringUtils.isNotBlank(filter.getName())) {
            spec = spec.and(equalsIgnoreCase("name", filter.getName()));
        }
        if (StringUtils.isNotBlank(filter.getBreed())) {
            spec = spec.and(equalsIgnoreCase("breed", filter.getBreed()));
        }
        if (StringUtils.isNotBlank(filter.getSupplier())) {
            spec = spec.and(equalsIgnoreCase("supplier", filter.getSupplier()));
        }
        return spec;
    }

    private static Specification<Dog> equalsIgnoreCase(String attribute, String value) {
        String normalized = value.toLowerCase();
        return (root, query, cb) -> cb.equal(cb.lower(root.get(attribute)), normalized);
    }
}
