package com.inheritance;

public class Recursion {
	static int i = 1;

	static void method(int n) {

		if (n == 0) {
			return;
		}
		System.out.println(i + ":" + "java is simple");
		i++;
		method(n - 1);

	}

	public static void main(String[] args) {
		method(10);

	}

}
