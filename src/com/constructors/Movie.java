package com.constructors;

import java.util.Scanner;

public class Movie {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter movie time");
		String time=sc.next();
		System.out.println("enter age:");
		int age=sc.nextInt();
		
		switch(time) {
		case "mor" -> {
			int ticket_price=100;
			System.out.println("morning show : "+ticket_price);
			if(age<12) {
				int discount=(ticket_price*50/100);
				int final_price=ticket_price-discount;
				System.out.println(discount);
				System.out.println(final_price);
				
			}
		}
		case "mat" ->{
			System.out.println("matnee show");
		  int ticket_price=150;
		  if(age<12) {
				int discount=(ticket_price*50/100);
				int final_price=ticket_price-discount;
				System.out.println(discount);
				System.out.println(final_price);
				
			}

		}
		case "eve" ->{
			System.out.println("evening show");
			int ticket_price=200;
			if(age<12) {
				int discount=(ticket_price*50/100);
				int final_price=ticket_price-discount;
				System.out.println(discount);
				System.out.println(final_price);
				
			}

		}
		}
	}
}
	
