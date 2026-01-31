package com.javaintro;

public class Bmw {
//static variable
	static String company = "BMW";
//instance variable
	String carmodel;
	int carnumber;
	// static block
	static {
		System.out.println("Welcome to bmw");
	}
	// instance block
	{
		System.out.println("which model u choose");

	}

//static method
	static void car() {
		System.out.println("car name:" + company);

	}

	// instance method
	void customerdetails() {
		System.out.println("car model:" + carmodel);
		System.out.println("car number:" + carnumber);
	}

	public static void main(String[] args) {
		Bmw obj = new Bmw();
		obj.carmodel = "m5 series";
		obj.carnumber = 5;
		obj.customerdetails();
		// another object
		Bmw obj1 = new Bmw();
		obj1.carmodel = "m3 series";
		obj1.carnumber = 3;
		obj1.customerdetails();

	}

}
