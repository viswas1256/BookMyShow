package com.constructors;

import java.util.Scanner;

public class Fib {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter range");

		int range = sc.nextInt();
		int a = 0;
		int b = 1;
		int c;
		System.out.print(a + " " + b + "");
		for (int i = 1; i <= range; i++) {
			c = a + b;
			a = b;
			b = c;
			System.out.print(" " + c);
		}sc.close();
	}

}
