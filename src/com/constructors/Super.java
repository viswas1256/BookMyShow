package com.constructors;
 class Paarent{
    Paarent(){
    	System.out.println("parent");
    }
//	 void show() {
//		 System.out.println("parent class");
//	 }
 }
 
 class Cchild extends Paarent{
	 Cchild(){
		 
	 }
//	 void hello() {
//		 super.show();
//		 System.out.println("child called parent");
//	 }
 }

public class Super {

	public static void main(String[] args) {
		new Cchild();

	}

}
