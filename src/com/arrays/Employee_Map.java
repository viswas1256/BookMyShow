package com.arrays;

import java.util.ArrayList;
import java.util.*;

public class Employee_Map {
	int emp_id;
	String emp_name;
	int emp_sal;
	 Employee_Map(int emp_id,String emp_name,int emp_sal) {
		 this.emp_id=emp_id;
		 this.emp_name=emp_name;
		 this.emp_sal=emp_sal;
	}
	 	@Override
	    public String toString() {
	        return "Employee{id=" + emp_id +
	               ", name=" + emp_name +
	               ", salary=" + emp_sal + "}";
	    }
	 
}
class Data{
	public static void main(String[]args) {
		Employee_Map em=new Employee_Map(1,"jhon",10000);
		Employee_Map em1=new Employee_Map(2,"prashu",15000);
		Employee_Map em2=new Employee_Map(3,"ajith",20000);
		Employee_Map em3=new Employee_Map(4,"mahesh",7000);
		Employee_Map em4=new Employee_Map(5,"krish",30000);
		
		List<Employee_Map> li=new ArrayList<>();
		li.add(em);
		li.add(em1);
		li.add(em2);
		li.add(em3);
		li.add(em4);
	    
		Map<Integer,Employee_Map> m=new HashMap<>();
		m.put(em.emp_id, em);
		m.put(em1.emp_id, em1);
		m.put(em2.emp_id, em2);
		m.put(em3.emp_id, em3);
		m.put(em4.emp_id, em4);
		
		for(Map.Entry<Integer,Employee_Map> entry:m.entrySet()) {
			System.out.println(entry.getKey() +" "+entry.getValue());
		}




	}
}
