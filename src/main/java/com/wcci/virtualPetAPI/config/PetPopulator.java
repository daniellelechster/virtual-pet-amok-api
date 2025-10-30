package com.wcci.virtualPetAPI.config;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.wcci.virtualPetAPI.repository.PetRepository;
import com.wcci.virtualPetAPI.entity.PetEntity;




@Component
public class PetPopulator implements CommandLineRunner {

    private PetRepository PetRepository;

    public PetPopulator(PetRepository petRepository) {

        this.PetRepository = petRepository;

    }

    @Override 
    public void run(String...args) {
        PetEntity petEntity1 = new PetEntity();
        petEntity1.setName("Tina");

        PetEntity petEntity2 = new PetEntity();
        petEntity2.setName("Aria");

        PetEntity petEntity3 = new PetEntity();
        petEntity3.setName("Falkor");

        PetEntity petEntity4 = new PetEntity();
        petEntity4.setName("Luna");

        PetEntity petEntity5 = new PetEntity();
        petEntity5.setName("Pookie");

        PetRepository.saveAll(Set.of(petEntity1, petEntity2, petEntity3, petEntity4, petEntity5));

    }
}