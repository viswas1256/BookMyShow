package com.constructors;

public class Product {
	int id;
	String name;
	double price;
	int quantity;

	Product(int id, String name, double price, int quantity) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;

	}

	double calculate(double total) {
		total = this.price * this.quantity;
		return total;
	}

	void apply(double discount) {
		discount = this.price * discount / 100;
		System.out.println(discount);
		price = price - discount;
		
	}

	void display() {
		System.out.println(id);
		System.out.println(name);
		System.out.println(price);
		System.out.println(quantity);
		System.out.println(calculate(10));


	}

	public static void main(String[] args) {
		Product obj=new Product(1,"jungle",500,2);
		obj.apply(10);
		obj.display();
		
		

	}

}
