package com.javaintro;

public class Employee {
	int id;
	String name;
	int salary;

	Employee() {
		this.id = 1;
		this.name = "krunal";
		this.salary = 10000;
		display();
	}

	Employee(int id, String name, int salary) {

		this.id = id;
		this.name = name;
		this.salary = salary;
		display();

	}

	Employee(Employee m) {
		this.id = m.id;
		this.name = m.name;
		this.salary = m.salary;
		display();

	}

	void display() {
		System.out.println("id:" + id);
		System.out.println("name:" + name);
		System.out.println("salary:" + salary);
		System.out.println("....................");
	}

	public static void main(String[] args) {
		new Employee();
		Employee obj1 = new Employee(2, "vijay", 50000);
		new Employee(obj1);

	}

}
