package com.database;

public class Student {
	int cust_id;
	String cust_name;
	long cust_ph;
	String cust_email;
	String cust_address;
	int cust_age;
	Student(){
		
	}
	public Student(int cust_id,String cust_name,long cust_ph,String cust_email,String cust_address,int cust_age){
		this.cust_id=cust_id;
		this.cust_name=cust_name;
		this.cust_ph=cust_ph;
		this.cust_email=cust_email;
		this.cust_address=cust_address;
		this.cust_age=cust_age;
	}

}
