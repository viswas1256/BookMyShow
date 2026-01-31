package com.constructors;

import java.util.Scanner;

public class ArmStrong {
	static int count = 0;
	static int n;

	static void display(int n) {
		while (n != 0) {
			n = n / 10;
			count++;
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int num = sc.nextInt();
		int original = num;
		int sum = 0;
		n = num;
		display(num);
		while (num != 0) {
			int power = 1;
			int digit = num % 10;
			for (int i = 1; i <= count; i++) {
				power = power * digit;
			}
			sum += power;
			num = num / 10;

		}
		sc.close();
		if (sum == original) {
			System.out.println("it is a armstrong number");
		} else {
			System.out.println("not armstrong number");
		}

	}

}
