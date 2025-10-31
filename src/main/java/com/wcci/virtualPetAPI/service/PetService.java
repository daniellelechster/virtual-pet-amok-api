package com.wcci.virtualPetAPI.service;

import java.util.List;

import com.wcci.virtualPetAPI.Entity.VirtualPet;

public interface PetService {
    VirtualPet createVirtualPet(VirtualPet virtualPet);

    List<VirtualPet> getAllVirtualPets();

    VirtualPet getVirtualPetById(Long id);

    void deleteVirtualPet(Long id);

}
