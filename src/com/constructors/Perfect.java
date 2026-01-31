package com.constructors;

import java.util.Scanner;

public class Perfect {
	static boolean perfectornot(int n) {
		boolean status = false;
		int sum = 0;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		if (sum == n) {
			return true;
		}
		return status;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		boolean status = perfectornot(num);
		if (status==true) {
			System.out.println("perfect");
		} else {
			System.out.println("not perfect");
		}sc.close();

	}

}
