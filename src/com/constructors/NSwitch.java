package com.constructors;

import java.util.Scanner;

public class NSwitch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter ur choice");
		int choice = sc.nextInt();

		switch (choice) {
		case 1 -> {
			System.out.println("break fast");
			System.out.println("enter ur budget");
			int budget = sc.nextInt();
			switch (budget) {
			case 100 -> System.out.println("basic meal");
			case 200 -> System.out.println("premium meal");
			}
		}
		case 2 -> {

			System.out.println("lunch");
			System.out.println("enter ur budget");
			int budget = sc.nextInt();
			switch (budget) {
			case 100 -> System.out.println("basic meal");
			case 200 -> System.out.println("premium meal");
			}

		}
		case 3 -> {

			System.out.println("lunch");
			System.out.println("enter ur budget");
			int budget = sc.nextInt();
			switch (budget) {
			case 100 -> System.out.println("basic meal");
			case 200 -> System.out.println("premium meal");
			}

		}

		}sc.close();

	}

}
