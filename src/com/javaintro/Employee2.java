package com.javaintro;

public class Employee2 {
	static int a = 0;

	void repeat() {
		a++;
		System.out.println(a);
		if (a == 10) {
			System.out.println("end");

		} else {
			repeat();
		}
	}

	public static void main(String[] args) {
		Employee2 obj = new Employee2();
		obj.repeat();

	}
}
