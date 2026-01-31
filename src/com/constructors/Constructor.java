package com.constructors;

public class Constructor {
	int a =10;
	int b;
	String c;
	
	Constructor(){
		//this(100,200);
		
		System.out.println("no arg constructor");
		
	}
	Constructor(int a){
		this.a=a;
		System.out.println("one arg constructor :"+this.a);
		
	}
		
	Constructor(int a,int b){
		this.a=900;
		this.b=100;
		System.out.println(this.a+" "+this.b);
	
		
	}
	 Constructor(String c) {
		 this.c=c;		
	}
	


	public static void main(String[] args) {
	     Constructor obj =new Constructor();

	}

}
