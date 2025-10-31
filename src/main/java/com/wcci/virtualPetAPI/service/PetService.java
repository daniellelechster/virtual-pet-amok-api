package com.wcci.virtualPetAPI.service;

import java.util.List;

import com.wcci.virtualPetAPI.entity.VirtualPet;

public interface PetService {
    VirtualPet createVirtualPet(VirtualPet virtualPet);

    List<VirtualPet> getAllVirtualPets();

    VirtualPet getVirtualPetById(Long id);

    void deleteVirtualPet(Long id);

}
