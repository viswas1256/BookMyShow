package com.constructors;

import java.util.Scanner;
public class Multi_loop {
	int reverse=0;

	int  display(int num) {
	if(num!=0) {
			
		
		int digit=num%10;
		reverse=reverse*10+digit;
		return display(num/10);
		}
	return reverse;
		
	}

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("entyer");
		int num=sc.nextInt();
		Multi_loop obj=new Multi_loop();
		obj.display(num);
		if(obj.reverse==num) {
			System.out.println("p");
			
		}

	}

}
