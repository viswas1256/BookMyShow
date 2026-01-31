package com.exception;

public class Try_catch_finally_return {
	static void display() {
		try {
			System.out.println("jj");
		}catch(Exception e) {
			System.out.println("hello");
		}
		finally {
			System.out.println("finally");
		}
		System.out.println("main method ended");
	}

	public static void main(String[] args) {
		display();
	}

}
