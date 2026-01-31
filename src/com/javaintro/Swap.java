package com.javaintro;

public class Swap {
	int a = 10;
	int b = 20;
	int c = a;

	public static void main(String[] args) {
		Swap obj = new Swap();
		obj.a = obj.b;

		System.out.println(obj.c);

	}

}
