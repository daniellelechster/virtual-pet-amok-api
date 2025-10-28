package com.wcci.virtualPetAPI.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.wcci.virtualPetAPI.entity.VirtualPet;
import com.wcci.virtualPetAPI.repository.VirtualPetRepository;

@Component
public class VirtualPetPopulator implements CommandLineRunner {

    private VirtualPetRepository VirtualPetRepository;

    public VirtualPetPopulator(VirtualPetRepository VirtualPetRepository) {

        this.VirtualPetRepository = VirtualPetRepository;

    }

    @Override 
    public void run(String...args) {
        VirtualPet virtualPet1 = new VirtualPet();
        virtualPet1.setName("Tina");

        VirtualPet virtualPet2 = new VirtualPet();
        virtualPet2.setName("Aria");

        VirtualPet virtualPet3 = new VirtualPet();
        virtualPet3.setName("Falkor");

        VirtualPet virtualPet4 = new VirtualPet();
        virtualPet4.setName("Luna");

        VirtualPet virtualPet5 = new VirtualPet();
        virtualPet5.setName("Pookie");

        virtualPetRepository.saveall(Set.of(virtualPet1, virtualPet2, virtualPet3, virtualPet4, virtualPet5));

    }
}