package services;

import entities.People;

public class PeopleService {

	public static double menorAltura(People[] vect) {
		validarArray(vect);
		double menorAltura = vect[0].getHeight();
		for (People p : vect) {
			if (p.getHeight() < menorAltura) {
				menorAltura = p.getHeight();
			}
		}
		return menorAltura;
	}

	public static double maiorAltura(People[] vect) {
		validarArray(vect);
		double maiorAltura = vect[0].getHeight();
		for (People p : vect) {
			if (p.getHeight() > maiorAltura) {
				maiorAltura = p.getHeight();
			}
		}
		return maiorAltura;
	}

	public static double mediaAlturaMulheres(People[] vect) {
		double somaAlturaMulheres = 0;

		validarArray(vect);
		for (People p : vect) {
			if (p.getGender().equalsIgnoreCase("F")) {
				somaAlturaMulheres += p.getHeight();
			}
		}
		int qtdMulheres = quantidadeMulheres(vect);
		if (qtdMulheres == 0) {
			return 0.0;
		}
		return somaAlturaMulheres / qtdMulheres;
	}

	public static int quantidadeHomens(People[] vect) {
		int quantidadeHomens = 0;
		validarArray(vect);
		for (People p : vect) {
			if (p.getGender().equalsIgnoreCase("M")) {
				quantidadeHomens += 1;
			}
		}
		return quantidadeHomens;
	}

	public static int quantidadeMulheres(People[] vect) {
		int quantidadeMulheres = 0;
		validarArray(vect);
		for (People p : vect) {
			if (p.getGender().equalsIgnoreCase("F")) {
				quantidadeMulheres += 1;
			}
		}
		return quantidadeMulheres;

	}

	private static void validarArray(People[] vect) {
		if (vect == null || vect.length == 0) {
			throw new IllegalArgumentException("Array nao pode ser vazio");
		}
	}

}
