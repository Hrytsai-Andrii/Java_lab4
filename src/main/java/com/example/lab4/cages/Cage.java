package com.example.lab4.cages;

import java.util.ArrayList;
import java.util.List;

import com.example.lab4.animals.Animal;

public abstract class Cage<T extends Animal> {
	protected int maxPlaces;
	protected List<T> animals;

	public Cage(int maxPlaces) {
		super();
		this.maxPlaces = maxPlaces;
		this.animals = new ArrayList<>();
	}

	public int getMaxPlaces() {
		return maxPlaces;
	}

	public int getOccupiedPlaces() {
		return animals.size();
	}
	
	public void addAnimal(T animal) throws AllPlaceOccupiedException {
		if (this.getOccupiedPlaces() < this.getMaxPlaces()) {
			this.animals.add(animal);
		} else {
			throw new AllPlaceOccupiedException("All place in this cage are occupied");
		}
	}
	
	public T removeAnimal(String animalName) throws NoExistingAnimalException {
		for (int i = 0; i < this.animals.size(); i++) {
	        T animal = this.animals.get(i);
	        if (animal.getName().equals(animalName)) {
	            return this.animals.remove(i);
	        }
	    }
	    throw new NoExistingAnimalException("Animal with name '" + animalName + "' not found");
	}
}
