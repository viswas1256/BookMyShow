package com.javaintro;

import java.util.Scanner;

public class KotakBank {
	static int accno;
	static String name;
	static int deposit;
	static int withdraw;
	static int balance;
	static int pin = 3443;

	static void acNo() {
		System.out.println("your account number : " + accno);
	}

	static void accHolderName() {
		System.out.println("account holder  name : " + name);
	}

	static void deposite() {
		System.out.println("deposite amount:" + deposit);
		balance = deposit + balance;

	}

	static void withdraww() {
		System.out.println("amount withdraw" + withdraw);
		balance = balance - withdraw;
	}

	static void enterPin(int enteredpin) {
		if (enteredpin == pin) {
			System.out.println("total balance = " + balance);
		} else {
			System.out.println("wrong pin");
		}
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("please enter accno : ");

		accno = input.nextInt();
		System.out.println("please enter ur name : ");

		name = input.next();
		System.out.println("please enter the amount u want to deposite : ");

		deposit = input.nextInt();
		System.out.println("please enter the amount u want to withdraw : ");

		withdraw = input.nextInt();
		System.out.println("enter pin : ");

		int enteredpin = input.nextInt();
		acNo();
		accHolderName();
		deposite();
		withdraww();
		enterPin(enteredpin);

		input.close();
	}

}
