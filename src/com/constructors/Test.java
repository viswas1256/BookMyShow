package com.constructors;


class Parent {
	int a=10;
	
	Parent() {
		
		System.out.println("no arg constructor");

	}

	Parent(int a) {
		System.out.println("one arg constructor : " + a);

	}
}
	class Child extends Parent {
		Child() {
			
			System.out.println("super called parent one arg constructor");
		}

	}

	public class Test {

		public static void main(String[] args) {
			new Child();

		}

	}

