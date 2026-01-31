package com.string_handling;

public class Substring_palindrome {

	public static void main(String[] args) {
		String s="malayalam";
		int range=3;
		for(int i=0;i<=s.length()-range;i++) {
			String fir=s.substring(i,i+range);
			String rev=new StringBuilder(fir).reverse().toString();
			if(fir.equals(rev)) {
				System.out.println("pal : "+fir);
			}
		}
	}

}
