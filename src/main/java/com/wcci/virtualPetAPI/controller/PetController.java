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
    PetService petService;
    @Id

    //retrieve pets
    @GetMapping
    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    //retrieve by id
    @GetMapping("/{id}")
    public List<Pet> findAllPets() {
        return this.petService.getAllPets();
    }

    //add pet
    @PostMapping("/new")
    public addPet createPet(@RequestBody Pet newPet) {
        return petRepository.save(newPet);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable() Long id) {
        petService.deletePet(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("path/{id}")
    public String putMethodName(@PathVariable String id, @RequestBody String entity) {
        //TODO: process PUT request
        
        return entity;
    }


}