package com.atm;

import java.util.Scanner;

public class AtmSimulationImp extends SettersGetters implements AtmSimulationInterface {
 int balance=50000;
	static int pin=4455;
	Scanner sc=new Scanner(System.in);
	

	@Override
	public void checkBalance() { 
		System.out.println("enter pin");
		int pinn=sc.nextInt();
		if(pinn==pin) {
			System.out.println("Total balance : "+balance);
		}
		else {
			System.out.println("you have entered wrong pin");
		}
		
	}

	@Override
	public void deposit(SettersGetters sg) {
		System.out.println("enter pin :");
		int pinn=sc.nextInt();
		if(pinn==pin) {
			balance+=getDepositeAmount();
			System.out.println("deposite amount : "+getDepositeAmount());
			System.out.println("total balance : "+balance);
		}
		else {
			System.out.println("you have entered wrong pin");
		}
		
	}

	@Override
	public void withdraw(SettersGetters sg) {
		int pinn=sc.nextInt();
		if(pinn==pin) {
			balance-=getWithDrawAmount();
			System.out.println("withdraw amount : "+getWithDrawAmount());
			System.out.println("total balance : "+balance);
		}
		else {
			System.out.println("you have entered wrong pin");
		}
	
	}

	@Override
	public void changePin(SettersGetters sg) {
		System.out.println("enter old pin : ");
		int pinn=sc.nextInt();
		if(pinn==pin) {
			System.out.println("enter new pin : ");
			int newPin=sc.nextInt();
			pin=newPin;
			System.out.println("your new pin is : "+pin);
		}
	}

}
