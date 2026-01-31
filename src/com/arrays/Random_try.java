package com.arrays;

import java.util.Scanner;

public class Random_try {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int random = (int) (Math.random() * 10.0);
		char ch;
		do {
			int count1 = 3;
			int count2 = 3;
			do {
				System.out.println("enter a player 1 number");

				int num1 = sc.nextInt();
				System.out.println("enter player 2 number");
				int num2 = sc.nextInt();
				System.out.println("both players have ");
				if (num1 == random) {
					count1--;
					break;
				} else if (num2 == random) {
					count2--;
					break;
				}
				if (num1 != random) {
					count1--;
				}
				if (num2 != random) {
					count2--;
				}
			} while (count1 > 0 && count2 > 0);
			if (count1 == count2) {
				System.out.println("its a tie");
			} else if (count1 > count2) {
				System.out.println("player1 wins");
			} else {
				System.out.println("player2 wins");
			}
			System.out.println("random number is :" + random);
			System.out.println("do u want to play another game if yes enter y");
			ch = sc.next().toLowerCase().charAt(0);
			if (ch == 'y') {
				continue;
			} else {
				break;
			}

		} while (ch == 'y');
		sc.close();
	}
}
