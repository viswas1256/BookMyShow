package com.javaintro;

//class Bike{
//	int value =10;
//	static void method(Bike obj) {
//		obj.value=50;
//}
//}
public class Call {
	int value = 10;

static void method(Call obj) {
	obj.value=50;
}

	public static void main(String[] args) {
		Call b = new Call();
		b.value = 30;
		System.out.println("before pasing : " + b.value);
	    method(b);
		System.out.println("after passing : " + b.value);

	}

}