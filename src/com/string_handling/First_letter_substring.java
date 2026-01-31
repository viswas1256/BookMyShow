package com.string_handling;

public class First_letter_substring {

	public static void main(String[] args) {
		String s="java is simple when u practice";
		String[] s1=s.split(" ");
		int n=0;
		while(n<s1.length) {
			s1[n]=s1[n].substring(0,1).toUpperCase()+s1[n].substring(1);
			System.out.print(s1[n]+" ");
			n++;
		}
	}

}
 