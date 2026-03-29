package com.daycare.pets.registry.repository.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class PetsRegistryEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String species;
    private String race;
    private String owner;
    private Integer age;
  
    public PetsRegistryEntity(String name, String species, String race, String owner, Integer age) {
        this.name = name;
        this.species = species;
        this.race = race;
        this.owner = owner;
        this.age = age;
    }
    
    public PetsRegistryEntity(Long id, String name, String species, String race, String owner, Integer age) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.race = race;
        this.owner = owner;
        this.age = age;
    }

    public PetsRegistryEntity() {
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSpecies() {
        return species;
    }
    public void setSpecies(String species) {
        this.species = species;
    }
    public String getRace() {
        return race;
    }
    public void setRace(String race) {
        this.race = race;
    }
    public String getOwner() {
        return owner;
    }
    public void setOwner(String owner) {
        this.owner = owner;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "PetsRegistry [id=" + id + ", name=" + name + ", species=" + species + ", race=" + race + ", owner="
                + owner + ", age=" + age + "]";
    }

}
