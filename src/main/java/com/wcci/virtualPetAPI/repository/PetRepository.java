package com.wcci.virtualPetAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wcci.virtualPetAPI.entity.VirtualPet;

public interface PetRepository extends JpaRepository<VirtualPet, Long> {

}
