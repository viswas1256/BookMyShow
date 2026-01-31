package com.constructors;

import java.util.Scanner;

public class Nthwhile {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter nth number:");
		int n = sc.nextInt();
		int count=0;
		int num=2;
		while (true) {
			boolean flag = true;
			int j=2;
			while(j<=num/2) {
				if(num%j==0) {
					flag=false;
					break;
				}
				j++;
			}
			if(flag) {
				count++; 
				if(count==n) {
					System.out.println("nth prime is :"+num);
					break;
				}
			}
			num++;

		}

	}

}
