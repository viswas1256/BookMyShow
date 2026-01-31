package com.interview;

public class Fib_recursion {
	static int display(int num) {
		if(num<=1) {
			return num;
		}
		
		return num* display(num-1);
	}

	public static void main(String[] args) {
		System.out.println(display(5));

	}

}
