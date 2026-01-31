package com.constructors;

public class Person {
	Person(){
		System.out.println("Person Created");
	}
	

} 
class Student extends Person{
	Student(){
		this(10);
		System.out.println("child1");

	}
	Student(int a){
		super();
		
	}
	

	public static void main(String[] args) {
		Student obj=new Student();


	}
	}

