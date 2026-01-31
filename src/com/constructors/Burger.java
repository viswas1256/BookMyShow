package com.constructors;

import java.util.Scanner;

public class Burger {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter ur food : 1.burger,2.pizza,3.coffee,4.exit");
		int choice=sc.nextInt();
		int charge=0;
		while(true) {
			switch(choice) {
			case 1:
				charge+=100;
			case 2:
				charge+=200;
			case 3:
				charge+=50;
			case 4:
				System.out.println("exit");
				
			}
		}

	}

}
