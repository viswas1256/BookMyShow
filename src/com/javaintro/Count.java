package com.javaintro;

public class Count {
	static int count = 0;
	void count1() {
		System.out.println("hello");
	}
	void count2() {
		System.out.println("welcome");
	}
	Count(){
		count++;
		System.out.println(count);
	}

	public static void main(String[] args) {
		new Count();
		new Count();
		new Count();
		System.out.println(Count.count);

	}

}
