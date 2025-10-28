package com.example.lab4;

import java.util.ArrayList;
import java.util.List;

import com.example.lab4.animals.Animal;
import com.example.lab4.cages.Cage;

public final class Zoo {
	public List<Cage<? extends Animal>> cages = new ArrayList<>();
	
	public int getCountOfAnimals(){
		return cages.stream().mapToInt(cage -> cage.getOccupiedPlaces()).sum();
	}
	
	public void addCage(Cage<? extends Animal> newCage ){ 
		cages.add(newCage);
	}
}
