package com.arrays;

public class String_palindrome {

	public static void main(String[] args) {
		String pal="MAdAM";
		String rev="";
		for(int i=pal.length()-1;i>=0;i--) {
			rev=rev+pal.charAt(i);
		}
		if(pal.equals(rev)) {
			System.out.println("its a palindrome");
		}
		else {
			System.out.println("not a palindrome");
		}
	}
 
}
