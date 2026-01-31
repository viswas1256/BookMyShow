package com.arrays;

public class Thrible_pattern {

	public static void main(String[] args) {
		String s = "abc";
		String a = "";
		for (int i = 0; i < s.length(); i++) {
			for (int j = 0; j < s.length(); j++) {
				if(i==j) {
					continue;
				}
				for(int k=0;k<s.length();k++) {
					if(k==i||k==j) {
						continue;
					}
					a+=s.charAt(i);
					a+=s.charAt(j);
					a+=s.charAt(k);
					System.out.println(a);
					a="";
				}
			
			}
			

		}
	}

}
