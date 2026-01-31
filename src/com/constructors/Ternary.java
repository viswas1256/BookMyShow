package com.constructors;
import java.util.Scanner;

public class Ternary {

	public static void main(String[] args) {
		System.out.println("enter marks :");
		Scanner input=new Scanner(System.in);
		int marks=input.nextInt();
		String grade;
		grade=(marks>=90)?"A":(marks>=80)?"B":(marks>=70)?"C":"D";
		System.out.println(grade);
		input.close();
	}	


}
