package com.javaintro;

public class Split {
	int data=270;
	void split() {
		int data=270;
		int x =data/100;
		data=data%100;
		
	
		int y =data/50;
		data=data%50;
		
		int z =data/10;
		data=data%10;
		
		System.out.println("hundreds : "+x);
		System.out.println("fifties : "+y);
		System.out.println("tens : "+z);
		
	}

	public static void main(String[] args) {
		Split obj  =new Split();
		obj.split();
	}

}
