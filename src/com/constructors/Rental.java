package com.constructors;

public class Rental {
	String model;
	int pricePerDay;
	int days=1;
	Rental(String model,int pricePerDay ){
		this.model=model;
		this.pricePerDay=pricePerDay;
        
	}
	Rental(String model,int pricePerDay,int days){
		this.model=model;
		this.pricePerDay=pricePerDay;
		this.days=days;
		
	}
	 void display() {
		System.out.println("............................");
		System.out.println("model : "+this.model);
		System.out.println("price per day : "+this.pricePerDay);
		System.out.println("no.of days : "+days);
		System.out.println("total rental cost : "+(pricePerDay*days));
		
	}

	public static void main(String[] args) {
		Rental r1 = new Rental("volvo",500);
		Rental r2 = new Rental("BMW",1000,5);
		
		r1.display();
		r2.display();

	}

}
