package com.constructors;

import java.util.Scanner;

public class Meal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("we have the types pls choose 1");
		System.out.println("1.Breakfast");
		System.out.println("2.lunch");
		System.out.println("3.Dinner");
		System.out.println("enter ur choice");
		int choice = sc.nextInt();
		System.out.println("enter budget");
		int budget = sc.nextInt();
		switch (choice) {
		case 1 -> {
			System.out.println("u choose breakfast");
			checkbudget(budget);
		}
		case 2 -> {
			System.out.println("u choose lunch");
			checkbudget(budget);
		}
		case 3 -> {
			System.out.println("u choose dinner");
			checkbudget(budget);
		}
		}
	}

	static void checkbudget(int budget) {
		if (budget <= 100) {
			System.out.println("sry ur budget is too low");
		} else if (budget > 200) {
			System.out.println("premium meal is selected");
		} else if (budget > 100 && budget <= 200) {
			System.out.println("basic meal is selected");
		}

	}

}
