package com.exception;

public class Try {
	public static void main(String[] args) {
		System.out.println("main method started");
		try {
			System.out.println(0.0/0);
		}catch(Exception e){
			System.err.println("dont us zeros");
			e.toString();
			System.out.println(e.toString());
		}
		System.out.println("main method ended");
	}

}
