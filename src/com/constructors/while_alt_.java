package com.constructors;

import java.util.Scanner;

public class while_alt_ {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter range");
		int num = sc.nextInt();
		int count = 0;
		
		while (num <= 50) {
			 int j = 2;

			boolean flag = true;
			while (j <=num / 2) {
				if (num % j == 0) {
					flag = false;
					break;
				}
				j++;
			}
			if (flag) {
				count++;
				if (count % 2 != 0) {
					System.out.println(num);
				}
			}sc.close();
			num++;
		}
	}

}
