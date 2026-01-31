package com.string_handling;

public class First_capital {

	public static void main(String[]args) {
		String s="java is simple when you practice";
		String[]s1=s.split(" ");
		int n=0;
		while(n<s1.length) {
			char c=s1[n].charAt(0);
			c=Character.toUpperCase(c);
			String newword=c+"";
			for(int i=1;i<s1[n].length();i++) {
				newword+=s1[n].charAt(i);
			}
			s1[n]=newword;
			System.out.print(s1[n]+" ");
			n++;

		}
		
	}
	

}
