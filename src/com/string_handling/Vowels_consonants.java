package com.string_handling;

public class Vowels_consonants {
	static void display() {
		int count_vowels = 0;
		int count_consonents = 0;
		String s = "Hello world";
		s=s.toLowerCase();
		String vowels = "aeiou";
		vowels=vowels.toLowerCase();

		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == ' ') {
				continue;
			} else {
				boolean isvowel = false;
				for (int j = 0; j < vowels.length(); j++) {
					if (s.charAt(i) == vowels.charAt(j)) {
						count_vowels++;
						isvowel = true;
						break;
					}
				}
				if (!isvowel) {
					count_consonents++;
				}

			}
		}

		System.out.println("vowels count is: " + count_vowels);
		System.out.println("Consonants count is: " + count_consonents);
	}

	public static void main(String[] args) {
		display();

	}

}
