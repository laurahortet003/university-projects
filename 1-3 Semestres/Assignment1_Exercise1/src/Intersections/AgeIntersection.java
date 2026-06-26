package Intersections;

import java.util.ArrayList;
import java.util.Scanner;

public class AgeIntersection {

	public static void main(String[] args) {
		try (Scanner input = new Scanner(System.in)) {

			System.out.print("Enter the number of students for Group A: ");
			int sizeA = input.nextInt();

			System.out.print("Enter the number of students for Group B: ");
			int sizeB = input.nextInt();

			int[] groupA = new int[sizeA];
			int[] groupB = new int[sizeB];

			System.out.print("Please enter the ages for Group A: ");
			for (int i = 0; i < groupA.length; i++) {
				System.out.print("Student " + (i + 1) + " age: ");
				groupA[i] = input.nextInt();
			}

			System.out.print("Please enter the ages for Group B: ");
			for (int i = 0; i < groupB.length; i++) {
				System.out.print("Student " + (i + 1) + " age: ");
				groupB[i] = input.nextInt();
			}

			ArrayList<Integer> intersection = new ArrayList<>();

			for (int i = 0; i < groupA.length; i++) {
				for (int j = 0; j < groupB.length; j++) {
					if (groupA[i] == groupB[j]) {
						intersection.add(groupA[i]);
						break;
					}
				}
			}

			System.out.println("\nResults");
			if (intersection.isEmpty()) {
				System.out.println("no common ages were found between the groups");

			} else {
				System.out.println("The intersection of ages is: " + intersection);
			}
		} catch (Exception e) {
			System.out.println("Enter a valid number (1,2,3...)");
		}

	}

}
