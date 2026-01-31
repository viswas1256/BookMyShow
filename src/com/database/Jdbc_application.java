package com.database;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.sql.ResultSet;;

//import com.mysql.cj.protocol.Resultset;
public class Jdbc_application extends Driver_connection implements Get_methods{

	public void insert_method(Student s) throws ClassNotFoundException, SQLException {
		connect();
		PreparedStatement ps = con.prepareStatement("insert into customer values(?,?,?,?,?,?)");
		ps.setInt(1,s.cust_id );
		ps.setString(2, s.cust_name);
		ps.setLong(3, s.cust_ph);
		ps.setString(4,s.cust_email);
		ps.setString(5,s.cust_address);
		ps.setInt(6, s.cust_age);
		ps.executeUpdate();
		System.out.println("success...");

	}

	public void update_method(){

	}

	@Override
	public void select_method() throws ClassNotFoundException, SQLException {
		connect();
		PreparedStatement ps = con.prepareStatement("select * from customer");
		ResultSet rs= ps.executeQuery();
		while(rs.next()) {
			 int id = rs.getInt("cid");
		        String name = rs.getString("cname");
		        long ph = rs.getLong("cphone");
		        String email = rs.getString("cemail");
		        String addr = rs.getString("caddress");
		        int age = rs.getInt("cage");

		        System.out.println(id + " | " + name + " | " + ph + " | " + email + " | " + addr + " | " + age);		}
	}

}
