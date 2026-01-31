package com.javaintro;

public class Spy {
	int a = 1412;
	int sum = 0;
	int product = 1;
	int digit;

	void display() {
		while (a > 0) {
			int digit = a % 10;
			sum += digit;
			product *= digit;
			a /= 10;
		}
	
		if (sum == product) {
			System.out.println("its a spy number");
		} else {
			System.out.println("not a spy number");
		}

	}

	public static void main(String[] args) {
		Spy obj = new Spy();
		obj.display();

	}

}
