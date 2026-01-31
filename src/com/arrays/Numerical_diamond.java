package com.arrays;

public class Numerical_diamond {

	public static void main(String[] args) {
		int n=4;
		int num=1;
		for(int i=1;i<=n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(num+" ");
				num++;
			}
			
			System.out.println();
		}
		num-=n;
		for(int i=num-1;i>=1;i--) {
			for(int j=num;j>i;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(num+" ");
				num++;
			}
			num=num-1/2;
			System.out.println();
		}
	}

}
