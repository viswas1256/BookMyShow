package com.arrays;

public class Hallow_pattern {

	public static void main(String[] args) {
		int n=10;
		for(int i=0;i<n;i++) {
			for(int j=0;j<=i;j++) {
				if(i==j||i==n-1||i+j==i) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

}
//if (j == 0 || i == j || i == n - 1)
