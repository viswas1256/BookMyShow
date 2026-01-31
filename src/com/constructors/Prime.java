package com.constructors;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter range");
		int range=sc.nextInt();
 		for(int i=2;i<=range;i++) {
			boolean status =true;
			for(int j=2;j<=i-1;j++) {
				if(i%j==0) {
					status=false;
					break;
				}
			}
			if(status) {
				System.out.print(i+ " ");
			}
		}sc.close();
	}
}

