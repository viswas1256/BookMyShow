package com.javaintro;

import java.util.Scanner;

public class Book {
	String authorName;
	double price;
	String bookTitle;
	static double discount = 10;
	static int id;

	void choose() {
		System.out.println("author name : " + authorName);
		System.out.println("price : " + price+"$");
		System.out.println("booktitle : " + bookTitle);
		price = price - (price * discount / 100);
		System.out.println("discount : " + discount + "%");
		System.out.println("final price : " + price+"$");
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Book obj1 = new Book();
		obj1.authorName = "sivaji";
		obj1.price = 150;
		obj1.bookTitle = "the person";

		Book obj2 = new Book();
		obj2.authorName = "arjun";
		obj2.price = 250;
		obj2.bookTitle = "the jungle land";
		Book obj3 = new Book();

		obj3.authorName = "harsha";
		obj3.price = 1500;
		obj3.bookTitle = "what is annoying";
		System.out.println("please enter id : ");
		id = input.nextInt();
		if (id == 1) {
			obj1.choose();
		} else if (id == 2) {
			obj2.choose();
		} else if (id == 3) {
			obj3.choose();
		} else {
			System.out.println("id exceeded>>>>>>>>>>>>>>>>>>>3");
		}
		input.close();

	}

}
