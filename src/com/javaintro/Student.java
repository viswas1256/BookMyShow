package com.javaintro;

public class Student {
	 int id =1;
	String name;
	int age;
	int marks;
	void student1(){
		String name = "arjun";
		int age = 20;
		int marks = 250;
		System.out.println("student1 name : "+name);
		System.out.println("student1 age : "+age);
		System.out.println("student1 marks : "+marks);
		System.out.println("student1 id is : "+id++);
		System.out.println("-------------------------");
		student2();

		
	}
	void student2(){
		String name = "kiran";
		int age = 20;
		int marks = 270;
		System.out.println("student2 name : "+name);
		System.out.println("student2 age : "+age);
		System.out.println("student2 marks : "+marks);
		System.out.println("student2 id is : "+id++);
		System.out.println("-------------------------");
		student3();
		
	}
	void student3(){
		String name = "pavan";
		int age = 19;
		int marks = 300;
		System.out.println("student3 name : "+name);
		System.out.println("student3 age : "+age);
		System.out.println("student3 marks : "+marks);
		System.out.println("student3 id is : "+id++);
		System.out.println("-------------------------");

		
	}



	public static void main(String[] args) {
		Student obj =new Student();
		obj.student1();
	
	}

}
