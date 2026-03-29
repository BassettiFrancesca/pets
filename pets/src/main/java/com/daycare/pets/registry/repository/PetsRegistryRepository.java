package com.daycare.pets.registry.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.daycare.pets.registry.repository.entity.PetsRegistryEntity;


public interface PetsRegistryRepository extends CrudRepository<PetsRegistryEntity, Long> {

    List<PetsRegistryEntity> findByOwner(String owner);
    List<PetsRegistryEntity> findByNameAndOwner(String name, String owner);

}
