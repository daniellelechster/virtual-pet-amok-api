package com.wcci.virtualPetAPI.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.persistence.Id;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/pets")  //("/api/books")
public class PetController {
    @Autowired
    PetService petService;
    @Id


    @PostMapping("/new")
    public void addPet(@RequestBody Pet pet) {
        this.petService.createPet(pet);
    }

    @GetMapping()
    public List<Pet> findAllPets() {
        return this.petService.getAllPets();
    }
    

}
