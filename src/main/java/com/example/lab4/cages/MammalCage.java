package com.example.lab4.cages;

import com.example.lab4.animals.Mammal;

public class MammalCage<T extends Mammal> extends Cage<T> {

	public MammalCage(int maxPlaces) {
		super(maxPlaces);
	}
}
