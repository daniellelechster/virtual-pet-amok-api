package com.wcci.virtualPetAPI.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.persistence.Id;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/pets")  //("/api/books")
public class PetController {
    @Autowired
    VirtualPetService petService;
    @Id

    //retrieve pets
    @GetMapping
    public List<VirtualPet> getAllVirtualPets() {
        return virtualPetRepository.findAll();
    }

    //retrieve by id
    @GetMapping("/{id}")
    public List<VirtualPet> findAllVirtualPets() {
        return this.virtualPetService.getAllVirtualPets();
    }

    //add pet
    @PostMapping("/new")
    public addVirtualPet createVirtualPet(@RequestBody VirtualPet newVirtualPet) {
        return virtualPetRepository.save(newVirtualPet);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVirtualPet(@PathVariable() Long id) {
        virtualPetService.deleteVirtualPet(id);
        return ResponseEntity.noContent().build();
    }  


}