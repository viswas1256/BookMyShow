package com.javaintro;

import java.util.Scanner;

public class Cricket {
	String name;
	String country;
	String iplfranchise;
	int runs;
	double average;
	int id;
	static int choose;

	void check() {
		System.out.println("Player ID: " + id);
		System.out.println("Name: " + name);
		System.out.println("Country: " + country);
		System.out.println("IPL Franchise: " + iplfranchise);
		System.out.println("Runs: " + runs);
		System.out.println("Average: " + average);
	}

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);

		Cricket obj = new Cricket();
		obj.id = 1;
		obj.name = "virat kohli";
		obj.country = "India";
		obj.iplfranchise = "RCB";
		obj.runs = 8661;
		obj.average = 39.54;
		Cricket obj1 = new Cricket();
		obj1.id = 2;
		obj1.name = "Dhoni";
		obj1.country = "India";
		obj1.iplfranchise = "CSK";
		obj1.runs = 4661;
		obj1.average = 29.54;
		Cricket obj2 = new Cricket();
		obj2.id = 3;
		obj2.name = "Rohit Sharma";
		obj2.country = "India";
		obj2.iplfranchise = "MI";
		obj2.runs = 7661;
		obj2.average = 32.54;
		System.out.println("please choose id from 1 to 3 : ");
		choose = input.nextInt();

		if (choose == obj.id) {
			obj.check();
		} else if (choose == obj1.id) {
			obj1.check();
		} else if (choose == obj2.id) {
			obj2.check();
		} else {
			System.out.println("Invalid ID selected.");
		}
		input.close();

	}

}
