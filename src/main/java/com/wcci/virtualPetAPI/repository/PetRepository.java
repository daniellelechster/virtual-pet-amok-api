package com.wcci.virtualPetAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wcci.virtualPetAPI.entity.PetEntity;

public interface PetRepository extends JpaRepository<PetEntity, Long> {

}
