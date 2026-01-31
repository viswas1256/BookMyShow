package com.string_handling;

public class Count_sentence {

	public static void main(String[] args) {
		String s="java is simple when you practice";
		String[] arr=s.split(" ");
		int count=0;
		for(String a:arr) {
			count++;
		}
		System.out.println(count);
	}

}
