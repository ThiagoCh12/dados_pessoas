package program;

import java.util.Locale;
import java.util.Scanner;

import entities.People;
import services.PeopleService;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		int n;
		do {
			System.out.println("Informe a quantidade de pessoas: ");
			n = sc.nextInt();
			sc.nextLine();
		}while(n<=0);
			
		People[] people = new People[n];
		
		double height;
		String gender, name;
		
		for(int i = 0; i < people.length; i++) {
			System.out.printf("Enter the %d° name: ", i+1);
			name = sc.nextLine();
			do {
				System.out.printf("Enter the %d° height: ", i+1);
				height = sc.nextDouble();
			}while(height <= 0);
			sc.nextLine();
			do {
				System.out.printf("Enter the %d° gender (M/F): ", i+1);
				
				gender = sc.nextLine();
				gender = gender.toUpperCase();
			}while(!gender.equals("F") && !gender.equals("M"));
			people[i] = new People(name, height, gender);
			
		}
		
		System.out.println("============+= LISTA DE CADASTROS ==============");
		int count = 1;
		for(People p : people) {
			System.out.printf("%d - %s | %.2fm | %s%n", count, p.getName(), p.getHeight(), p.getGender());
			count += 1;
		}
		System.out.println("=============RELATÓRIO DE CADASTROS=============");
		System.out.printf("Menor altura: %.2fm%n", PeopleService.menorAltura(people));
		System.out.printf("Maior altura: %.2fm%n",PeopleService.maiorAltura(people));
		if (PeopleService.quantidadeMulheres(people) == 0) {
		    System.out.println("Não há mulheres cadastradas.%n");
		} else {
		    System.out.printf("Média de alturas das mulheres: %.2f%n", 
		                       PeopleService.mediaAlturaMulheres(people));
		}

		System.out.printf("Quantidade de homens cadastrados: %d%n", PeopleService.quantidadeHomens(people));
		System.out.printf("Quantidade de mulheres cadastradas: %d%n", PeopleService.quantidadeMulheres(people));
		
		sc.close();
	}

}
