package com.javaintro;

import java.util.Scanner;

public class Ascii {
	public static int getacciivalue(char ch) {
		return (int) ch;
	}

	public static char getcharacter(int ascii) {//65
		return (char) ascii; //A
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter a single character or ASCII number:");

		String input = scanner.next();
		//converting ascii value to character
		if (input.matches("\\d+")) {//0.....100,101....."65"
			int ascii1 = Integer.parseInt(input);//65
			char ch1 = getcharacter(ascii1);
			
			System.out.println("character for ascii " + ascii1+" " + "is " + ch1);
        //converting character to ascii value
		} else if (input.length() == 1) {//a=="1"
			char ch2= input.charAt(0);//1
			int ascii2 = getacciivalue(ch2);
			System.out.println("the ascii value " + ch2+" " + "is " + ascii2);

		} else {
			System.out.println("invalid input");
		}
		scanner.close();

	}

}
