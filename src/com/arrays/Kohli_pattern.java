package com.arrays;

public class Kohli_pattern {

	public static void main(String[] args) {
		String s="kohli";
		int n=5;
		char c=65;
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				if(i==j || i+j==n+1) {
					System.out.print(s.charAt(i-1)+ " ");
				}
				else {
					System.out.print(c+" ");
					c++;
				}
			}
			System.out.println();
		}
	}

}
