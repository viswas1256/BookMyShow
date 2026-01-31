package com.javaintro;

public class Repeat {
	char a = '\u0000';

	void display() {
//		char a='\u0000';
		a++;
		int b = a;
		System.out.println(b);
		if (b == 100) {
			System.out.println("end");
		} else {
			display();
		}

	}

	public static void main(String[] args) {
		Repeat obj = new Repeat();
		obj.display();
	}

}
