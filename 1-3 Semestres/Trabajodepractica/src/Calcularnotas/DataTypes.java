package Calcularnotas;

import java.util.Scanner;

public class DataTypes {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int myInt = 37;
		System.out.println(myInt);

		double myDouble = 1.56;
		System.out.println(myDouble);

		char myChar = 'a';
		System.out.println(myChar);

		boolean myBoolean = true;
		myBoolean = false;
		System.out.println(myBoolean);

		String myString = "Hola, java!";
		System.out.println(myString);

		System.out.println("do you like programing? true/false");
		boolean LikePrograming = sc.nextBoolean();

		while (!LikePrograming) {

			System.out.println("give it a chance. " + " do you like programing? true/false");

			LikePrograming = sc.nextBoolean();
		}
		if (LikePrograming) {
			System.out.println("Nice! keep learning");

		} else {
			System.out.println("Give it a chance");

			sc.close();

		}

	}
}
