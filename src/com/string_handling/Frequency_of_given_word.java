package com.string_handling;

public class Frequency_of_given_word {

	public static void main(String[] args) {
		String s = "programming";
		for (int i = 0; i < s.length(); i++) {
			boolean flag = true;
			for (int j = 0; j < i; j++) {
				if (s.charAt(i) == s.charAt(j)) {
					flag = false;
					break;

				}
			}
			if (flag) {
				int count = 0;
				for (int j = i; j < s.length(); j++) {
					if (s.charAt(i) == s.charAt(j)) {
						count++;
					}
				}

				System.out.println(s.charAt(i) + "-" + count);
			}
		}
	}

}
