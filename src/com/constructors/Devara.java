package com.constructors;

import java.util.Scanner;

public class Devara {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number : ");
		int a=sc.nextInt();
		 if(a%5==0 &&a%3==0) {
			System.out.println("fizz and buzz");
		}
		else if(a%3==0) {
			System.out.println("fizz");
		}
		else if(a%5==0) {
			System.out.println("buzz");
		}
	
		else {
			System.out.println(a);
		}
		 sc.close();

	}

}
