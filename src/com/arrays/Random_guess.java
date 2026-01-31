package com.arrays;

import java.util.Scanner;
import java.util.Random;

public class Random_guess {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random ran = new Random();
		int random = ran.nextInt(100) + 1;
		int count1 = 3;
		int count2 = 3;
		System.out.println("welcome to random guess game");
		System.out.println("enter first player choice");
		int first = sc.nextInt();
		System.out.println("enter second player choice");
		int second = sc.nextInt();
		do {
			if (random == first) {
				System.out.println("first wins");
				count1--;
				break; 
			} else if (random == second) {
				System.out.println("second wins");
				count2--;
				break;  
			} 
			System.out.println("my guess is: " + random);
			break;
		} while (count1>0 && count2>0);
		if (count1 ==count2) {
			System.out.println("tie");
		} else if (count1 <count2) {
			System.out.println("first wins");
		}
		
		sc.close();
	}

}
