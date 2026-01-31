package com.inheritance;

public class Vehicle {
	String brand;
	int speed;

	Vehicle(String brand, int speed) {
		this.brand = brand;
		this.speed = speed;
	}

	Vehicle() {
		this.brand = "unknown";
		this.speed = 0;
	}

	void display() {
		System.out.println("brand : " + brand);
		System.out.println("speed : " + speed);
	}

}

class Car extends Vehicle {
	String fuel_type;
	String model;

	Car(String brand, int speed,String fuel_type) {
		super(brand, speed);
		display();
	}

	Car(String fuel_type) {
		//super();
		this.fuel_type = fuel_type;
		fuel();

	}

	void fuel() {
		System.out.println("fuel type : " + fuel_type);

	}

	public static void main(String[] args) {
		new Car("BMW", 200,"petrol");
		new Car("petrol");
	}
}
