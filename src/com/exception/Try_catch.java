package com.exception;

public class Try_catch {

	public static void main(String[] args) {
//			try {
//				int x=10/0;
//			}catch(ArithmeticException e){
//				System.out.println("A");
//				try {
//					String s=null;
//					s.length();
//				}catch(NullPointerException ex){
//					System.out.println("B");
//				}
//			}catch(Exception e){
//				System.out.println("c");
//				
//			}
//			System.out.println("d");
		try {
			int a=10/0;
		}catch(NullPointerException e) {
			System.out.println("j");
		}catch(ArithmeticException e) {
			System.out.println("k");
		}
			
			
	}

}
