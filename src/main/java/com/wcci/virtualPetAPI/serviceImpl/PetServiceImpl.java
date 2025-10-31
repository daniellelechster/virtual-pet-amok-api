package com.wcci.virtualPetAPI.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.wcci.virtualPetAPI.repository.PetRepository;

import jakarta.transaction.Transactional;


public class PetServiceImpl implements PetService {

    @Autowired
    private PetRepository petRepository;

    @Override
    public VirtualPet createVirtualPet(VirtualPet virtualPet) {
        return PetRepository.save(virtualPet);
    }

    @Override
    public List<VirtualPet> getAllVirtualPets() {
        return petRepository.findAll();
    }

    @Override
    public VirtualPet getVirtualPetById(Long id) {
        return petRepository.getVirtualPetById(id).orElseThrow(() -> new RuntimeException("VirtualPet not found with id: " + id));
    }

    @Transactional
    public void deleteVirtualPet(Long id) {
        VirtualPet dbVirtualPet = getVirtualPetById(id);

        for (VirtualPet virtualPet : dbVirtualPet.getVirtualPets()) {
            virtualPet.getVirtualPets().remove(dbVirtualPet);
        }

        dbVirtualPet.getVirtualPets().clear();
        petRepository.delete(dbVirtualPet);
    }
}
