package com.string_handling;

public class Digits_to_last {
	public static void display(String a) {
		char[] arr=a.toCharArray();
		StringBuilder letter=new StringBuilder();
		StringBuilder digit=new StringBuilder();
		for(char c:arr) {
			if(Character.isDigit(c)) {
				digit.append(c);
			}
			else {
				letter.append(c);
			}	
		}
		String result=letter.toString()+digit.toString();
		System.out.println(result);
		
	}

	public static void main(String[] args) {
			display("A1B16FDC5R99");
			
	}

}
