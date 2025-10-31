package com.wcci.virtualPetAPI.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wcci.virtualPetAPI.Entity.VirtualPet;
import com.wcci.virtualPetAPI.repository.PetRepository;
import com.wcci.virtualPetAPI.service.PetService;

import jakarta.transaction.Transactional;

@Service
public class PetServiceImpl implements PetService {

    @Autowired
    private PetRepository petRepository;

    @Override
    public VirtualPet createVirtualPet(VirtualPet virtualPet) {
        return petRepository.save(virtualPet);
    }

    @Override
    public List<VirtualPet> getAllVirtualPets() {
        return petRepository.findAll();
    }

    @Override
    public VirtualPet getVirtualPetById(Long id) {
        return petRepository.findById(id).orElseThrow(() -> new RuntimeException("VirtualPet not found with id: " + id));
    }

    @Transactional
    public void deleteVirtualPet(Long id) {
        VirtualPet dbVirtualPet = getVirtualPetById(id);

        
        petRepository.delete(dbVirtualPet);
    }
}
