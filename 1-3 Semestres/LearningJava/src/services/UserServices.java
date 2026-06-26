package services;

import java.util.Scanner;

import models.UserEntity;

public class UserServices {

	public UserEntity create() {
		UserEntity user = new UserEntity();
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("What is your name? ");
		String name = scanner.nextLine();
		System.out.println("What is your last Name? ");
		String lastName = scanner.nextLine();
		System.out.println("What is your document? ");
		String document = scanner.nextLine();

		user.setName(name);
		user.setLastName(lastName);
		user.setDocument(document);
		
		scanner.close();
		
		return user;
	}
	
	public void delete() {
		UserEntity user = new UserEntity();
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("What is your name? ");
		String name = scanner.nextLine();
		System.out.println("What is your last Name? ");
		String lastName = scanner.nextLine();
		
		user.setName(name);
		user.setLastName(lastName);
		
		System.out.println(user);
		
	}
	
}
