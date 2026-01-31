package com.loops;

import java.util.Scanner;

public class Chocolate_machine {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter range of chocolates");
		int range=sc.nextInt();
		int free_choco=(range/5)*3;
		int total_choco=range+free_choco;
		int wrapper=total_choco;
		while(wrapper>=3) {
			int free_wrap=wrapper/3;
			total_choco+=free_wrap;
			wrapper=free_wrap+wrapper%3;
		}
	System.out.println("total_Choco"+total_choco);
		sc.close();
//					
		}
		

}


