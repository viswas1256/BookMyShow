package com.exception;

import java.util.Scanner;

public class Voter_exception {

	public static void main(String[] args) {
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("enter voter name");
			String name=sc.next();
			System.out.println("enter gender");
			String gender=sc.next();
			System.out.println("enter age");
			int age=sc.nextInt();
			sc.close();
			if(gender.charAt(0)!='m' && gender.charAt(0)!='f') {
				throw new invalid_gender_exception("please enter m for male and f for female");
			}
			if(age<0 || age>120) {
				throw new invalid_input_exception("please enter a valid age between 0 and 120");
			}
			if(age<=18) {
				throw new invalid_age_exception("people with above age 17 years are eligible");
			}
			System.out.println("application successful for"+name);
		}catch(invalid_gender_exception e) {
			System.err.println(e.toString());
		}
		catch(invalid_input_exception e) {
			System.err.println(e.toString());
		}
		catch(invalid_age_exception e) {
			System.err.println(e.toString());
		}
		finally {
			System.out.println("thank u");
		}
			}
	}


