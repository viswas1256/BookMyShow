package com.constructors;

import java.util.Scanner;

public class Primes {
	static void display(int n) {
		
		int count = 0;
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				count++;
			}
		
		}
		if(count==2) {
			System.out.print(n+" ");
		}
	
	}

	public static void main(String[] args) {
		for (int j = 50; j <= 100; j++) {
			display(j);
		}

	}

}
