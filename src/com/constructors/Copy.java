package com.constructors;

public class Copy {
	int id;
	int age;
	int height;
	int weight;

	Copy(int id, int age) {
		this.id = id;
		this.age = age;

	}

	Copy(Copy c, int height, int weight) {
		this.id = c.id;
		this.age = c.age;
		this.height = height;
		this.weight = weight;
	}

	public static void main(String[] args) {
		Copy obj = new Copy(1, 20);
		obj.display();
		Copy obj1 = new Copy(obj, 6, 90);
		obj1.display();

	}

	void display() {
		System.out.println(id);
		System.out.println(age);
		System.out.println(height);
		System.out.println(weight);
	}
}
