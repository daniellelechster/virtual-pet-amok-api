package main.java.com.wcci.virtualPetAPI.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;


@Entity
public class VirtualPetModel {
    
    @Id
    @GeneratedValue
    
    private Long id;
    private String description;
    private String name;
    private int hunger;
    private int thirst;
    private int boredom;
    



    public VirtualPetModel() {

    }

    public VirtualPetModel(String description, String name, int hunger, int thirst, int boredom) {
        this.description = description;
        this.name = name;
        this.hunger = hunger;
        this.thirst = thirst;
        this.boredom = boredom;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHunger() {
        return hunger;
    }

    public void setHunger(int hunger) {
        this.hunger = hunger;
    }


    public int getThirst() {
        return thirst;
    }

    public void setThirst(int thirst) {
        this.thirst = thirst;
    }

    public int getBoredom() {
        return boredom;
    }
    
    public void setBoredom(int boredom) {
        this.boredom = boredom;
    }
}




