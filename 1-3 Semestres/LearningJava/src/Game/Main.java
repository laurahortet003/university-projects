package Game;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		// MAD LIBS GAME
		
		Scanner scanner = new Scanner(System.in);  
		
		String adjetive1; 
		String noun1;
		String adjetive2; 
		String verb1; 
		String adjetive3;
		
		
		System.out.print("Enter an adjetive: ");
		adjetive1 = scanner.nextLine();
		System.out.print("Enter a noun (animal or person): ");
		noun1 = scanner.nextLine();
		System.out.print("Enter an adjetive: ");
		adjetive2 = scanner.nextLine();
		System.out.print("Enter a verb and with ing: ");
		verb1 = scanner.nextLine();
		System.out.print("Enter an adjetive: ");
		adjetive3 = scanner.nextLine();
		
		System.out.println("Today I went to a " + adjetive1 + " zoo. ");
		System.out.println("In a exhibit, I saw a " + noun1 + ". "); 
		System.out.println(noun1 + " was " + adjetive2 + " and " + verb1 + "! ");
		System.out.println("I was " + adjetive3 + "! ");
		
		scanner.close();

		 
	}

}
