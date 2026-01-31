package com.constructors;

import java.util.Scanner;

public class Factors {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number");
		int num = sc.nextInt();
	
			if (num == 0) {
				System.out.println("go outside and study from LKG");
			}
			for (int i = 1; i <= num; i++) {
				int count=0;
				if (num % i == 0) {
					for(int j=1;j<=num;j++) {
						if(i %j==0) {
							count++;
						}
					}if(count==2) {
						System.out.println(i);
					
					}
//					System.out.print(i + " ");
				}
			}
			sc.close();

		}

	}

