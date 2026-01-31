package com.javaintro;

public class Temperature {
	static int celsius = 30;
	static int fahrenheit = 56;
	static int finall;
	static int result;
	static void celsuistofarenheit() {
		System.out.println("celsius to fahrenheit is : ");
		result= (celsius * 9 / 5) + 32;

		System.out.println(result);

		
	}
	void farenheittocelsius() {
		System.out.println("farenheit to celsius is : ");
		finall  =(fahrenheit - 32) * 5 / 9;

		System.out.println(finall);

	}

	public static void main(String[] args) {
		celsuistofarenheit();
		Temperature obj = new Temperature();
		
		obj.farenheittocelsius();
		
		
	}

}
