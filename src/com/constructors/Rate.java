package com.constructors;

import java.util.Scanner;

public class Rate {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter no.ofvehicles:");
		int total_charges = 0;
		int counts = sc.nextInt();
		for (int i = 1; i <= counts; i++) {
			System.out.println("enter type:");
			int type = sc.nextInt();
			System.out.println("enters hours parked");
			int hours = sc.nextInt();
			int charge = 0;
			switch (type) {
			case 1:
				charge = 20 * hours;
				break;
			case 2:
				charge = 50 * hours;
				break;

			case 3:
				charge = 100 * hours;
				break;

			default:
				System.out.println("invalid");
			}
			System.out.println("charge for this vehicle : " + charge);
			total_charges += charge;

		}
		System.out.println("total hours : "+total_charges);

	}
}
