package com.wcci.virtualPetAPI.service;

import java.util.List;

import com.wcci.virtualPetAPI.entity.PetEntity;

public interface PetService {
    PetEntity createPetEntity(PetEntity petEntity);

    List<PetEntity> getAllPetEntities();

    PetEntity getPetEntityById(Long id);

    void deletePetEntity(Long id);

}
