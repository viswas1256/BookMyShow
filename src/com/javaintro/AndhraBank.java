package com.javaintro;

class ParentBank {
	String name;
	int balance;

	ParentBank(String name, int balance) {
		this.name = name;
		this.balance = balance;
		System.out.println("acc holder name : " + this.name);
		System.out.println("intital balance : " + this.balance);
	}

	void deposit(int amount) {
		this.balance += amount;
		System.out.println("total balance after deposite : " + this.balance);
		
	}

	void withdraw(int amount) {
		if (amount <= this.balance) {
			this.balance -= amount;
			System.out.println("total balance after withdraw : " + this.balance);
		} else {
			System.out.println("withdraw limit reached");
		}
	}
}

class ChildBank extends ParentBank {
	ChildBank(String name,int balance){
		super(name,balance);
	}
//	void finall(int amount) {
//		super.deposit(amount);
//	}
	void with(int amount) {
		super.withdraw(amount);
	}
}

public class AndhraBank {

	public static void main(String[] args) {
		ChildBank obj=new ChildBank("viswas",2000);
		obj.deposit(1000);
		obj.with(500);
		

	}

}
