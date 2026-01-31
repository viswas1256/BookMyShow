package com.javaintro;

public class Calculator {
	 int a =5;
	static int b =6;
	static void multiply() {
		Calculator obj1  = new Calculator();
		System.out.println("multiplied = "+ obj1.a*b);
		Calculator obj = new Calculator();
		obj.divide();
		
	}
	void divide() {
		System.out.println("division = "+(a %b));
		
	}
	void ex() {
		multiply();
		
	}

	public static void main(String[] args) {
		Calculator obj = new Calculator();
		obj.ex();	
	}

}
