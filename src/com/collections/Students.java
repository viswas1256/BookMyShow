package com.collections;
public class Students implements Comparable<Students>{
	int rollno;
	String name;
	int marks;

	public Students(int rollno, String name, int marks) {
		this.rollno = rollno;
		this.name = name;
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Students [rollno=" + rollno + ", name=" + name + ", marks=" + marks + "]";
	}

	@Override
	public int compareTo(Students o) {
		if(o.rollno>this.rollno) {
		return 1;
		}else if(o.rollno>this.rollno) {
			return -1;
		}else {
			return 0;
		}
	}
	
	
}
