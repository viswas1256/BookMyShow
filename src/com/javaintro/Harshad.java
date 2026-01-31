package com.javaintro;

public class Harshad {
	int a =18;
	int b;
	int c;
	int d;
	void display() {
		b=a%10;
		c=a/10;
		d=b+c;
		if(a%d ==0) {
			System.out.println("its a harshad number ");
		}
		else {
			System.out.println("not a harshad number");
		}
		
	}
	public static void main(String[] args) {
		Harshad obj= new Harshad();
		obj.display();

	}

}
