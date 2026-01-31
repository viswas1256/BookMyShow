package com.exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Num_check {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in); 
		try {
			int num1 = sc.nextInt();
			int num2 = sc.nextInt();
			System.out.println(num1 / num2);
		} catch (ArithmeticException e) {
			System.err.println("dont try with zero");
		} catch (InputMismatchException e) {
			System.err.println("dont give negative values");
		} catch (Exception e) {
			e.toString();
		} finally {
			System.out.println("execution completed" + "");
		}
		System.out.println("main method ended");
		sc.close();
	}

}
