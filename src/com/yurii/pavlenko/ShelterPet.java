package com.yurii.pavlenko;

/**
 * Represents a pet being registered in the shelter.
 */
public class ShelterPet {

    // Non-static initialization block
    // Runs for EVERY new object, BEFORE the constructor
    {
        System.out.println("We are starting registration of a new pet...");
    }

    /**
     * Public constructor for ShelterPet.
     */
    public ShelterPet() {
        System.out.println("Pet entry successfully created!");
    }
}