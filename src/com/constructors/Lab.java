package com.constructors;

public class Lab {

	public static void main(String[] args) {
		int x = 2;
		int result = x++ - ++x + x-- - --x + x++ - x + --x + x-- - ++x + x--;
		
		System.out.println(result);
		System.out.println(x);

	}
}
 