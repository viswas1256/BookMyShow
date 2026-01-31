package com.database;

import java.sql.SQLException;

public interface Get_methods {
	
	public void insert_method(Student s) throws ClassNotFoundException, SQLException;
	public void update_method();
	public void select_method() throws ClassNotFoundException, SQLException;

}
