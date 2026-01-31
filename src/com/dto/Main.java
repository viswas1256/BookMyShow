 package com.dto;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Dao_implementation dao=new Dao_implementation();
		Scanner sc=new Scanner(System.in);
		while(true) {
		System.out.println("1.add");
		System.out.println("2.select");
		System.out.println("3.get by id");
		System.out.println("4.exit");
		int choice =sc.nextInt();
		switch(choice){
		case 1:
		     System.out.print("Enter ID: ");
             int id = sc.nextInt();
             sc.nextLine();
             System.out.print("Enter Name: ");
             String name = sc.nextLine();
             System.out.print("Enter Email: ");
             String email = sc.nextLine();
             System.out.print("Enter Department: ");
             String dept = sc.nextLine();
             dao.add_method(new Employee(id,name,email,dept));
             break;
             
		case 2:
			dao.select_method();
			break;
			
		case 3:
			System.out.println("enter id");
			int choice_id=sc.nextInt();
			dao.getById_method(choice_id);
			break;
		case 4:
			System.out.println("exit");
			sc.close();
			return;
			
		default:
			System.out.println("invalid case");
			break;
		}
	}
	}
}
