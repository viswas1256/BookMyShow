package com.constructors;

import java.util.Scanner;

public class Magic {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int num = sc.nextInt();
		int sum = 0;
		int digit = 0;
		while (num != 0) {
			digit = num % 10;
			sum = sum + digit;
			num = num / 10;
		}sc.close();

		while (sum != 0) {
			int digit1 = sum / 10;
			sum = sum % 10;
			if (digit1 + sum == 1) {
				System.out.println("its a magic number");
			} else {
				System.out.println("not a magic number");
				break;
			}
		}

	}
}

//50113 => 5+0+1+1+3=10 => 1+0=1