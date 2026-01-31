package com.javaintro;

public class Test1 {
	Integer empno=1;
	String ename ="viswas";
	Integer salary =5000;
	String hiredate ="july-2025";
	String experience = "5-years";
	Integer annual_salary;
	Integer bonus;
	{
		annual_salary=salary*12;
		bonus =(annual_salary*10)/100;
		
		System.out.println("empno : "+empno);
		System.out.println("ename : "+ename);

		System.out.println("salary per month : "+salary);

		System.out.println("hiredate : "+hiredate);
		System.out.println("experience : "+experience);
		System.out.println("annual salary is : "+annual_salary);
	    System.out.println("bonus is :"+bonus);
	    System.out.println("total salary is : "+(bonus + (annual_salary)));

	}

	public static void main(String[] args) {
		new Test1();

	}

}
