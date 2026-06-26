import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Please, enter your name:");
		String name = scanner.nextLine();

		System.out.println("Hello! " + name);

		System.out.println("Please, enter your age:");

		while (!scanner.hasNextInt()) {

			System.out.println("Error, please enter a valid number:");
			scanner.next();

		}
		int age = scanner.nextInt();

		// Convert age to months
		int months = age * 12;

		System.out.println("Hello! " + name + " you are " + months + " months old");

		System.out.println("What is your gpa: ");
		double gpa = scanner.nextDouble();

		System.out.println("your gpa is: " + gpa);
		
		System.out.println("Your are a student (true/flase): ");
		boolean isStudent= scanner.nextBoolean();
		
		System.out.println("Student: " + isStudent);
		
		scanner.close();
		
	}

}
