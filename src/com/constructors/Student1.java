package com.constructors;

public class Student1 {
 static int rollno=100;
	String name;
	String course;
	Student1(int rollno,String name,String course){
		Student1.rollno=rollno+1;
		this.name=name;
		this.course=course;
		display();
		
	}
	void display() {
		System.out.println(rollno);
		System.out.println(this.name);
		System.out.println(this.course);
		
	}

	public static void main(String[] args) {
		new Student1(rollno,"viswas","jfs");
	
		new Student1(rollno,"ajay","jfs");
	
	new Student1(rollno,"kiran","pfs");
	


		

	}

}
