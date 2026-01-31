package com.arrays;

public class Two_d_array_prime {
	static int prime = 2;

	static boolean isprime(int sum) {
		if(sum<=1) {
			return false;
		}
		if (sum >= 2) {
			for (int i = 2; i <= sum / 2; i++) {
				if (sum % i == 0) {
					return false;
				}
			}
		}
		return true;
	}

	static int getnum(int num) {
		if (isprime(num)) {
			int p = num;
			prime++;
			return p;
		}
		return getnum(prime++);
	}

	public static void main(String[] args) {
		int[][] arr = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if (isprime(i + j)) {
					arr[i][j] = getnum(prime);
				}
			}
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}
}
