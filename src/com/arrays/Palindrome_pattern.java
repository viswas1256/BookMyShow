package com.arrays;

public class Palindrome_pattern {
	public static void main(String[] args) {
		for (int i = 1; i <= 4; i++) {
			for (int s = i; s < 4; s++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
				if (j == i) {
					for (int k = i - 1; k >= 1; k--) {
						System.out.print(k);
					}
				}
			}
			System.out.println();

		}
	}

}
