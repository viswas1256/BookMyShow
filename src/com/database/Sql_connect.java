package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Sql_connect {

	public static void main(String[] args)throws ClassNotFoundException, SQLException {
		//load the driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("driver class loaded successfully");
		//get the connection
		Connection con=	DriverManager.getConnection("jdbc:mysql://localhost:3306/whatsapp","root","Visu123@");
		//create a statement
		Statement st=con.createStatement();
		//create a result set
		String s="select * from customerr";
		ResultSet rs=st.executeQuery(s);
//		while(rs.next()) {
//			System.out.println(rs.getInt(1));
//			System.out.println(rs.getString(2));
//			System.out.println(rs.getLong(3));
//			System.out.println(rs.getString(4));
//			System.out.println(rs.getString(5));
//			System.out.println(rs.getInt(6));
//			System.out.println("---------------------");
//
//
//		}
	}

}
