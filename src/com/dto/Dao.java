package com.dto;

import java.sql.SQLException;

public interface Dao {
	public void add_method(Employee e) throws ClassNotFoundException, SQLException;
	public void select_method()throws ClassNotFoundException, SQLException;
	public void getById_method(int id)throws ClassNotFoundException, SQLException;	
}
