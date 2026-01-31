package com.javaintro;

public class Simple {
	static int p = 5000;
	static int r = 5;
	static int t = 3;
	static double si;
	void simpleinterest() {
		si = ((p*r*t)/100);
		System.out.println("total interest for 3 years is : "+si);
		si = (p * r * (1.0 / 12)) / 100.0;
		System.out.println("interest for 1 month is : "+si);
	}
	public static void main(String[] args) {
		Simple obj = new Simple();
		obj.simpleinterest();

	}

}
