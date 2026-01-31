package com.javaintro;

public class Test2 {

	public static void main(String[] args) {
		method1();
		System.out.println(method2());
        int add=method2();
        System.out.println(add);
        method3(100,200);
        System.out.println(method4(1000,1000));
	}
	//method with no arguments and no return type
	static void method1() {
		int a=10+20;
		System.out.println(a);
		
	}
	//method with return type and no arguments
	static int method2() {
		int  a=20;
		return a;
	}
	//method with no return type and with argument
	static void  method3(int a,int b) {
		System.out.println(a+b);
	}
	//method with return type and argument
	static int method4(int c,int d) {
		return c+d;
	}

}
