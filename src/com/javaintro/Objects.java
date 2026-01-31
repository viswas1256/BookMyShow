package com.javaintro;

public class Objects {
	static void static1() {
		System.out.println("this is static 1");
		Objects obj  = new Objects();
		obj.instance1();
	}
	static void static2() {
		System.out.println("this is static 2");
		
	}
	void instance1() {
		System.out.println("this is instance 1");
		instance2();
	}
	void instance2() {
		System.out.println("this is instance 2");
		static2();
	}

	public static void main(String[] args) {
		static1();
	}
}
