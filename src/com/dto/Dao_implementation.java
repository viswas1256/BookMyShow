package com.dto;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Dao_implementation extends jdbc_connector implements Dao {
	public void add_method(Employee e) throws ClassNotFoundException, SQLException {
		connect();
		PreparedStatement ps = con.prepareStatement("insert into employee values(?,?,?,?)");
		ps.setInt(1, e.getId());
		ps.setString(2, e.getName());
		ps.setString(3, e.getEmail());
		ps.setString(4, e.getDept());
		ps.executeUpdate();
		System.out.println("successfully inserted");

	}

	public void select_method() throws ClassNotFoundException, SQLException {
		connect();
		PreparedStatement ps = con.prepareStatement("select * from employee");
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			int id = rs.getInt("emp_id");
			String name = rs.getString("emp_name");
			String email = rs.getString("emp_email");
			String deptname = rs.getString("emp_dept");
			System.out.println(id + " | " + name + " | " + email + " | "+deptname);
		}
	}

	public void getById_method(int id) throws ClassNotFoundException, SQLException {
		connect();
		PreparedStatement ps = con.prepareStatement("select * from employee where emp_id=?");
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			int ids = rs.getInt("emp_id");
			String name = rs.getString("emp_name");
			String email = rs.getString("emp_email");
			String deptname = rs.getString("emp_dept");
			System.out.println(ids + " | " + name + " | " + email + " | "+deptname);
			
		}

	}

	

}
