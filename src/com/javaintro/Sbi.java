package com.javaintro;

public class Sbi {
	static double balance = 1000;
	static String name = "sidha";

	static void deposit(double amount) {
		balance = balance + amount;
		System.out.println("deposite amount : " + amount);
		System.out.println("...........................");

	}

	static void withdraw(double amount) {
		if(amount <=balance) {
		balance = balance - amount;
		System.out.println("withdraw amount : " + amount);
		System.out.println("...........................");

	}
		else {
			System.out.println("insuficient funds");
			System.out.println("...........................");

		}
	}

	static void checkbalance() {
		System.out.println("total balance : " + balance);

	}

	public static void main(String[] args) {
		System.out.println("user name : " + name);
		System.out.println("...........................");
		System.out.println("current balance : " + balance);
		System.out.println("...........................");

		deposit(5000);
		checkbalance();
		System.out.println("...........................");


		withdraw(500);
		checkbalance();
		System.out.println("<><><><><><><><><><><><><><>");

	}

}
