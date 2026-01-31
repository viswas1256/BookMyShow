package com.string_handling;

public class count_characters {

	public static void main(String[] args) {
		String arr= "java is simple";
		int count=1;
		for(int i=0;i<arr.length();i++) {
			if(arr.charAt(i)==' '&& arr.charAt(i+1)!=' ') {
				count++;
			}
			
		}
		System.out.println(count);
		
	}

}
