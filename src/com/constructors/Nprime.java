package com.constructors;

import java.util.Scanner;

public class Nprime {

	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("choose nth prime number");
//		int n = sc.nextInt();
		boolean isprime = true;
		int count = 0;
		for (int i = 2; i <= 100; i++) {
			isprime = true;
			for (int j = 2; j <= i / 2; j++) {
				if (i % j == 0) {
					isprime = false;
					break;
				}

			}
			if (isprime) {
				count++;
				if (count%2!=0) {
					System.out.println("ur alternate prime is : " + i);

				}

			}

		}
	}
}
