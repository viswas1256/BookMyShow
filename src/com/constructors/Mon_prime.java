package com.constructors;

import java.util.Scanner;

public class Mon_prime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter first number");
		int first = sc.nextInt();
		System.out.println("enter second number");
		int second = sc.nextInt();
		int count1 = 0;
		int count2 = 0;
		int sum = 0;
		for (int i = 1; i <= first; i++) {
			if (first % i == 0) {
				count1++;

			}

		}
		for (int j = 1; j <= second; j++) {
			if (second % j == 0) {
				count2++;
			}

		}
		sc.close();
		if (count1 == 2 && count2 == 2) {
			sum = first + second;

			System.out.println("sum of numbers are:" + sum);
			boolean flag = true;
			for (int k = 2; k <= sum / 2; k++) {
				if (sum % k == 0) {
					flag = false;
					break;
				}

			}
			if (flag == false) {
				System.out.println("sum of both are not prime");
			} else {
				System.out.println("sum of both are prime");

			}

		}

		else {
			System.out.println("eithre 1 or 2 is not prime ");
		}

	}

}
