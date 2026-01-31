package com.javaintro;

public class Test {
 static {
		static1();
	}
 {
	 instance1();
 }
	void instance1() {
		System.out.println("instance1");
		instance2();
	}
	void instance2() {
		System.out.println("instance2");
	}
	static void static1() {
		System.out.println("static 1");
		static2();
	}
	static void static2() {
		System.out.println("static2");
		new Test();
	}


public static void main(String[] args) {
	
}

}
