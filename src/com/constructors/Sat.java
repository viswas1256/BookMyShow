package com.constructors;

public class Sat {
	static void hello1() {
		System.out.println("hel");
	}
	void hello() {
		this.hello1();
		System.out.println("hello");
	}
	

	public static void main(String[] args) {
		new Sat().hello();

	}
	}

