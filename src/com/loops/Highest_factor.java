package com.loops;

import java.util.Scanner;

public class Highest_factor {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter first number");
		int num1=sc.nextInt();
		System.out.println("enter second number");
		int num2=sc.nextInt();
		int count=0;
		for(int i=1;i<=num1&&i<=num2;i++) {
			if(num1%i==0 && num2%i==0) {
				count=i;
				System.out.println(count);

			}
		
		}
		sc.close();
	
		System.out.println(count);


	}

}
