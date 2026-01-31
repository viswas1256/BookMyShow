package com.string_handling;

public class Longest_word {

	public static void main(String[] args) {
		String s = "java multithreading improves synchronization performance and maintainability";
		String[] s1 = s.split(" ");
		String lar = s1[0];
		for (String q : s1) {
			if (lar.length() <= q.length()) {
				lar = q;
			}
		}
		System.out.println("largest word is: " + lar);
	}

}
