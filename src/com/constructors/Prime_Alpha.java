package com.constructors;

import java.util.Scanner;

public class Prime_Alpha {
	char a = 'A';

	void character(int c) {
		a += c - 1;
		System.out.println(a);
		a = 'A';
	}

	void display(int num) {
		for (int i = 2; i <= num; i++) {
			boolean flag = true;
			for (int j = 2; j <= i / 2; j++) {
				if (i % j == 0) {
					flag = false;
				}
			}
			if (flag) {
				System.out.println("prime numbers are:" + i);
				character(i);

			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter range");
		int range = sc.nextInt();
		Prime_Alpha obj = new Prime_Alpha();

		obj.display(range);
		sc.close();

	}

}
