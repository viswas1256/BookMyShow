package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Driver_connection {
	Connection con=null;
	public Connection connect() throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
//		System.out.println("driver loaded successfully");
		 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/whatsapp","root","Visu123@");
//		System.out.println("connection successfull");
		return con;
	}

}
