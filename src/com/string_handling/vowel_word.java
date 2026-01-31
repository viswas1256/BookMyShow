package com.string_handling;

public class vowel_word {

	public static void main(String[] args) {
		String s="java is simple w kn    hen you practice";
		String a[]=s.split(" ");
		for(String vowel:a) {
			char c=vowel.charAt(0);
			if(c=='a'||c=='e'||c=='i'||c=='u') {
				System.out.println(vowel);
			}
		}
	}

}
