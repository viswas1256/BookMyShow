package com.constructors;

import java.util.Scanner;
import java.util.ArrayList;

public class Squares {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter range");
		int range = sc.nextInt();
		int squares = 1;
		int number = 1;
		ArrayList<Integer> evenSquares = new ArrayList<>();
		while (number <= range) {
			squares = number * number;
			System.out.println("sqaures of" + " " + number + " " + "is" + " " + squares);
			number++;

			if (squares % 2 == 0) {
				evenSquares.add(squares);

			}

		}
		System.out.println(evenSquares);
		sc.close();

	}

}
