package com.example.lab4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.lab4.animals.*;
import com.example.lab4.cages.*;

public class ZooTest {

    private Zoo zoo;
    private BirdCage birdCage;
    private LionCage lionCage;
    private UngulateCage ungulateCage;

    @BeforeEach
    void setUp() {
        zoo = new Zoo();
        birdCage = new BirdCage(2);
        lionCage = new LionCage(1);
        ungulateCage = new UngulateCage(3);
        
        zoo.addCage(birdCage);
        zoo.addCage(lionCage);
        zoo.addCage(ungulateCage);
    }

    @Test
    void testAddAndCountAnimalsInZoo() throws AllPlaceOccupiedException {
        birdCage.addAnimal(new Eagle("Eagle1"));
        lionCage.addAnimal(new Lion("Lion1"));
        ungulateCage.addAnimal(new Giraffe("Giraffe1"));
        ungulateCage.addAnimal(new Zebra("Zebra1"));

        assertEquals(4, zoo.getCountOfAnimals());
    }

    @Test
    void testCountAfterRemovingAnimal() throws AllPlaceOccupiedException, NoExistingAnimalException {
        Bird eagle = new Eagle("Eagle2");
        birdCage.addAnimal(eagle);
        lionCage.addAnimal(new Lion("Lion2"));

        assertEquals(2, zoo.getCountOfAnimals());

        birdCage.removeAnimal("Eagle2");

        assertEquals(1, zoo.getCountOfAnimals());
    }
    
    @Test
    void testGetCountOfAnimalsAfterAddAndRemove() throws AllPlaceOccupiedException, NoExistingAnimalException {
        birdCage.addAnimal(new Eagle("Eagle1")); // 1
        lionCage.addAnimal(new Lion("Lion1")); // 2
        ungulateCage.addAnimal(new Giraffe("Giraffe1")); // 3
        ungulateCage.addAnimal(new Zebra("Zebra1")); // 4
        
        assertEquals(4, zoo.getCountOfAnimals());

        lionCage.removeAnimal("Lion1");
        
        assertEquals(3, zoo.getCountOfAnimals());
        
        ungulateCage.removeAnimal("Giraffe1");
        
        assertEquals(2, zoo.getCountOfAnimals());
    }
}