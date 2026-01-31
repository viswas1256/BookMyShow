package com.controller;

import java.sql.SQLException;

import com.database.Jdbc_application;
import com.database.Student;



public class Main {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Student s=new Student(600,"rayanam",8098978787l,"hfjjhsjhjh","kakinada",48);
		Jdbc_application jd=new Jdbc_application();
//		jd.insert_method(s);
		jd.select_method();
	}

}
