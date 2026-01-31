package com.string_handling;

public class Alternate_String {

	public static void main(String[] args) {
		String s = "hello world".replace(" ","");
		char[] arr = s.toCharArray();
		String s1 = "";
		String s2 = "";
		int n = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < 2; j++) {
				if (n < arr.length) {
					s1 += arr[n];
					n++;
				}
			}
			if (n >= arr.length) {
				break;
			}
			for (int j = 0; j < 2; j++) {
				if (n < arr.length) {
					s2 += arr[n];
					n++;
				}
			}
		}

		System.out.println(s1);
		System.out.println(s2);
	}

}
