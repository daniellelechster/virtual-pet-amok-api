package com.wcci.virtualPetAPI.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wcci.virtualPetAPI.entity.VirtualPet;
import com.wcci.virtualPetAPI.service.PetService;
import com.wcci.virtualPetAPI.repository.PetRepository;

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
    PetService petService;    

    //retrieve pets
    @GetMapping
    public ResponseEntity<List<VirtualPet>> getAllVirtualPets() {
        return ResponseEntity.ok(petService.getAllVirtualPets());
    }

    //retrieve by id
    @GetMapping("/{id}")
    public ResponseEntity<VirtualPet> getVirtualPetById(@PathVariable Long id) {
        ResponseEntity.ok(petService.getVirtualPetById(id));
    }

    //add pet
    @PostMapping("/new")
    public ResponseEntity<VirtualPet> createVirtualPet(@RequestBody VirtualPet newVirtualPet) {
        VirtualPet createdVirtualPet = petService.createVirtualPet(virtualPet);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdVirtualPet);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVirtualPet(@PathVariable Long id) {
        PetService.deleteVirtualPet(id);
        return ResponseEntity.noContent().build();
    }  
}