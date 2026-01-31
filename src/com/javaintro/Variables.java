package com.javaintro;


public class Variables {
	// static variables
	static String brand = "samsung";
	static int model = 31;
	
	//instance variables
	String name = "apple";
	int date = 81;

	public static void main(String[] args) {
		 new Variables();
		Variables.brand="vivo"; 
		Variables.model=32;
		System.out.println(Variables.brand);
		System.out.println(model);
		
		Variables c = new Variables();
		c.name="lava";
		c.date=35;
		System.out.println(c.name);
		System.out.println(c.date);
	}
}
