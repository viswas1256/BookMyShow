package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insert_data {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("driver class loaded successfully");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/whatsapp","root","Visu123@");
		PreparedStatement ps=con.prepareStatement("insert into customer values(?,?,?,?,?,?)");
		ps.setInt(1,100);
		ps.setString(2,"anandh_vihari");
		ps.setLong(3,75848948948l);
		ps.setString(4,"kskfjvkj@gmail.com");
		ps.setString(5,"hyderabad");
		ps.setInt(6,22);
		ps.executeUpdate();
		
		ps.setInt(1,101);
		ps.setString(2,"anandh_vihari");
		ps.setLong(3,75848948948l);
		ps.setString(4,"kskfjvkj@gmail.com");
		ps.setString(5,"hyderabad");
		ps.setInt(6,22);
		ps.executeUpdate();
		System.out.println("Success");
		
	}

}
