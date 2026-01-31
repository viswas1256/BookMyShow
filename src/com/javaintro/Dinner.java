package com.javaintro;

public class Dinner {
	

	public static void main(String[] args) {
		int bill=1875;
//		int tip_percent=10;
		int tip_amount;
		int total_bill;
		int split_bill;
		int remaining_amount;
		tip_amount =bill*10/100;
		total_bill=tip_amount+bill;
		split_bill=total_bill/4;
		remaining_amount =total_bill%4;
		System.out.println("tip amount : "+tip_amount);
		System.out.println("total bill : "+total_bill);
		System.out.println("split bill : "+split_bill);
		System.out.println("remaining amount : "+remaining_amount);
		

	}

}
