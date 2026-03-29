package com.daycare.pets;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.daycare.pets.registry.repository.PetsRegistryRepository;
import com.daycare.pets.registry.repository.entity.PetsRegistryEntity;


@SpringBootApplication
public class PetsApplication {

	public static void main(String[] args) {
		SpringApplication.run(PetsApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(PetsRegistryRepository repository) {
		return (args) -> {
			repository.save(new PetsRegistryEntity("Arale", "Dog", "Corgi", "Francesca", 5));
			repository.save(new PetsRegistryEntity("Goffredo", "Hedgehog", "African Pygmy", "Gianluca", 2));
		};
	}
	
}
