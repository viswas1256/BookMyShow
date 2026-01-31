package com.dasara_loops;

public class Child extends Parent {
static void display() {
	System.out.println("child instance method");
}

static void display1() {
	System.out.println("child static method");
}
public static void main(String[] args) {
	Parent obj=new Child();
	obj.display();
	Parent.display1();
}
}
