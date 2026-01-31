package com.inheritance;

import java.util.Scanner;

public class Units {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter no.of customers");
	int customer=sc.nextInt();
	sc.nextLine();
	for(int i=1;i<=customer;i++) {
		int bill=0;
		System.out.println("enter customer name");
		String cust_name=sc.nextLine();
		System.out.println("enter units consumed");
		int units=sc.nextInt();
		sc.nextLine();
		if(units<100) {
			bill=units*5;
		}
		else if(units<=200) {
			bill=100*5+((units-100)*7);
		}
		else if(units>200) {
			bill=100*5+100*7+((units-200)*7);

		}
		System.out.println("cust_name"+cust_name+"units : "+units+"bill : "+bill);
		System.out.println("__________________________________________");
	}

}
}
