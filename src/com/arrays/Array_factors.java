package com.arrays;

public class Array_factors {
	public static void main(String[] args) {
		int[] arr = { 18, 21, 52, 15, 22 };
		int n = 0;
		while (n < arr.length) {
			int num = arr[n];
			int temp = 0;
			int sum = 0;
			while (num > 0) {
				temp = num % 10;
				sum += temp;
				num = num / 10;
			}
			System.out.println(sum +" "+"factors are");
			for (int i = 1; i <= sum; i++) {
				if (sum % i == 0) {
					System.out.println(i);
				}
			}
			System.out.println("----------------");
			n++;
		}

	}
}
