package com.wcci.virtualPetAPI.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wcci.virtualPetAPI.Entity.VirtualPet;
import com.wcci.virtualPetAPI.service.PetService;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/api/pets")  //("/api/books")
public class PetController {
    @Autowired
    PetService petService;    

    //retrieve pets
    @GetMapping()
    public ResponseEntity<List<VirtualPet>> getAllVirtualPets() {
        return ResponseEntity.ok(petService.getAllVirtualPets());
    }

    //retrieve by id
    @GetMapping("/{id}")
    public ResponseEntity<VirtualPet> getVirtualPetById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(petService.getVirtualPetById(id));
    }

    //add pet
    @PostMapping("/new")
    public ResponseEntity<VirtualPet> createVirtualPet(@RequestBody VirtualPet newVirtualPet) {
        VirtualPet createdVirtualPet = petService.createVirtualPet(newVirtualPet);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdVirtualPet);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVirtualPet(@PathVariable("id") Long id) {
        petService.deleteVirtualPet(id);
        return ResponseEntity.noContent().build();
    }  
}