package program;

import java.util.Locale;
import java.util.Scanner;

import entities.People;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Informe a quantidade de pessoas: ");
		int n = sc.nextInt();
		People[] people = new People[n];
		
		double height;
		String gender, name;
		
		for(int i = 0; i < people.length; i++) {
			System.out.printf("Enter the %d° name: ", i+1);
			sc.nextLine();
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
		
		sc.close();
	}

}
