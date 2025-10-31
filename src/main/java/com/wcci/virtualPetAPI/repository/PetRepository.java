package com.wcci.virtualPetAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wcci.virtualPetAPI.Entity.VirtualPet;

public interface PetRepository extends JpaRepository<VirtualPet, Long> {

}
