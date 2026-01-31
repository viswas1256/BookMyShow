package com.javaintro;

public class Bank {
	String accountHolderName = "ajay";
	double balance = 12643;
	static long accno = 628192738827l; 
	static int count = 0;
	{
		System.out.println("accname: "+accountHolderName);
		System.out.println("baln1: "+balance);
		System.out.println("acno1 : "+accno);
	}
	Bank(){
		count++;
		System.out.println("total ojects created"+count);
		
	}
	public static void main(String[] args) {
		Bank obj1 = new Bank();
		obj1.accountHolderName ="naveen";
		obj1.balance = 2322;
        Bank.accno = accno+1;
        System.out.println("acc2:"+obj1.accountHolderName);
        System.out.println("baln2:"+obj1.balance);
        System.out.println("acno2:"+accno);
        obj1.accountHolderName ="krunal";
		obj1.balance = 233422;
        Bank.accno = accno+1;
        System.out.println("acc3:"+obj1.accountHolderName);
        System.out.println("baln3:"+obj1.balance);
        System.out.println("acno3:"+accno);
		
	}

}
