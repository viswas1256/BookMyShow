package com.constructors;

import java.util.Scanner;

public class Bonus {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter name : ");
		String name = sc.nextLine();
		System.out.println("enter years of experience");
		int years = sc.nextInt();
		System.out.println(name);
		System.out.println(years);
		if (years >=0 & years <=1) {
			System.out.println("bonus amount : " + 0);
		} 
		 else if (years >= 2 & years <= 4) {
			System.out.println("bonus amount : " + 5000);
		} else if (years >= 5 & years <= 9) {
			System.out.println("bonus amount : " + 10000);

		}
		else if (years >= 10) {
			System.out.println("bonus amount :" + 20000);
		}
		else {
			System.out.println("invalid expression");
		}
		sc.close();

	}

}
