package com.wcci.virtualPetAPI.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.wcci.virtualPetAPI.repository.PetRepository;

import jakarta.transaction.Transactional;


public class PetServiceImpl implements PetService {

    @Autowired
    private PetRepository petRepository;

    @Override
    public PetEntity createPetEntity(PetEntity petEntity) {
        return PetRepository.save(petEntity);
    }

    @Override
    public List<PetEntity> getAllPetEntities() {
        return petRepository.findAll();
    }

    @Override
    public PetEntity getPetEntityById(Long id) {
        return petRepository.getPetEntityById(id).orElseThrow(() -> new RuntimeException("PetEntity not found with id: " + id));
    }

    @Transactional
    public void deletePetEntity(Long id) {
        PetEntity dbPetEntity = getPetEntityById(id);

        for (PetEntity petEntity : dbPetEntity.getPetEntities()) {
            petEntity.getPetEntities().remove(dbPetEntity);
        }

        dbPetEntity.getPetEntities().clear();
        petRepository.delete(dbPetEntity);
    }
}
