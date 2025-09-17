package services;

import entities.People;

public class PeopleService {
	
	public static double menorAltura(People[] vect) {
		double menor = vect[0].getHeight();
		if(vect == null || vect.length == 0) {
			throw new IllegalArgumentException("Array nao pode ser vazio");
		}
		for(int i = 0; i < vect.length; i++) {
			if(vect[i].getHeight() < menor) {
				menor = vect[i].getHeight();
			}
		}
		return menor;
	}
}
