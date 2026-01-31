package com.constructors;

class hello {
	String name;
	int age;
	int marks;

	hello() {
		this("a",2,3);
		System.out.println("hello");
		
	}

	hello(String name, int age, int marks) {
		this.name = name;
		this.age = 21;
		this.marks = 4;
		System.out.println(this.name + this.age + this.marks);
	}
}
class bye extends hello{
	bye(String a,int b,int c){
		super(a,b,c);
	}
}
public class School {
	public static void main(String args[]){
		new bye("viswas",2,3);
	}

}
