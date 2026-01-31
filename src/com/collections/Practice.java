package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Practice {

	public static void main(String[] args) {
		Student s=new Student("ashok",18,"cse");
		Student s1=new Student("arjun",18,"cse");
		Student s2=new Student("ram",18,"cse");
		Student s3=new Student("vivek",18,"cse");
		Student s4=new Student("kalyan",18,"cse");
		
		List<Student> li=new ArrayList<>();
		li.add(s);
		li.add(s1);
		li.add(s2);
		li.add(s3);
		li.add(s4);
//		System.out.println(li);
//		for(Student st:li) {
//			System.out.println(st);
//		}
		System.out.println(li);
	}

}
