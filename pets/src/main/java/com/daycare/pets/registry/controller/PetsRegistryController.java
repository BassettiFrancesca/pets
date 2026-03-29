package com.daycare.pets.registry.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.daycare.pets.registry.repository.PetsRegistryRepository;
import com.daycare.pets.registry.repository.entity.PetsRegistryEntity;


@RestController
@RequestMapping("v1/registry")
public class PetsRegistryController {
    private PetsRegistryRepository petsRegistryRepository;

    public PetsRegistryController(PetsRegistryRepository petsRegistryRepository) {
        this.petsRegistryRepository = petsRegistryRepository;
    }

    @PostMapping("/save")
    public Long save(@RequestBody PetsRegistryEntity payload) {
        PetsRegistryEntity petsRegistryEntity = petsRegistryRepository.save(payload);
        Long id = petsRegistryEntity.getId();
        return id;
    }
    
    @GetMapping("/pets/{id}")
    public PetsRegistryEntity findById(@PathVariable Long id) {
        Optional<PetsRegistryEntity> optional = petsRegistryRepository.findById(id);
        if (optional.isEmpty()) {
            return null;
        } else {
            return optional.get();
        }
    }
    
    @GetMapping("/pets/owners/{owner}")
    public List<PetsRegistryEntity> findByOwner(@PathVariable String owner) {
        return petsRegistryRepository.findByOwner(owner);
    }

    @GetMapping("/pets")
    public List<PetsRegistryEntity> findAll() {
        return (List<PetsRegistryEntity>) petsRegistryRepository.findAll();
    }
    
    @GetMapping("/pets/{name}/owners/{owner}")
    public List<PetsRegistryEntity> findByNameAndOwner(@PathVariable String name, @PathVariable String owner) {
        return petsRegistryRepository.findByNameAndOwner(name, owner);
    }
    
    @DeleteMapping("/pets/{id}")
    public void deleteById(@PathVariable Long id) {
        petsRegistryRepository.deleteById(id);
    }  
    
}
