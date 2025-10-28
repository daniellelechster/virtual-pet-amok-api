package com.wcci.virtualPetAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wcci.virtualPetAPI.entity.VirtualPetModel;

public interface PetRepository extends JpaRepository<VirtualPetModel, Long> {

}
