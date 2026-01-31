package com.constructors;

import java.util.Scanner;

public class Primes1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		int count=0;
		for(int i=n1;i<=n2;i++) {
			count=0;
			for(int j=1;j<=i;j++) {
				if(i%j==0) {
					count++;
				}
				
			}if(count==2) {
				System.out.println(i);
			}
		}
	}

}
