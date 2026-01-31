package com.javaintro;

import java.util.Scanner;

public class Union {
	long accno;
	static int balance;
	static int pin;
	static int deposite;
	static int withhdraw;

	
	// Scanner input = new Scanner(System.in);
	static void deposit() {
		System.out.println("deposite amount = " +deposite);
		balance = deposite + balance;
		System.out.println("final amount = " + balance);
	}

	static void withdraw() {
		System.out.println("withdraw amount = " +withhdraw);
		balance = balance - withhdraw;
		System.out.println("final amount = " + balance);
	}

	static void checkbalance() {
		System.out.println("total balance = " + balance);
	}

	static void changepin() {
		pin = pin + 1;
		System.out.println("new pin = " + pin);
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		//Union obj1 = new Union();
		System.out.println("enter initial amount");
		balance = input.nextInt();
		System.out.println("enter deposite amount : ");
		deposite = input.nextInt();
		System.out.println("enter withdraw amount");
		withhdraw = input.nextInt();
		deposit();
		withdraw();
		checkbalance();
		input.close();
	}

}
