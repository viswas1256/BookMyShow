package com.collections;


import java.util.Arrays;

public class Apply {

	public static void main(String[] args) {
		
		Students[] stu= {new Students(101,"ravi",300),
				new Students(104,"naresh",400),
				new Students(107,"rishi",200),
				new Students(102,"martin",100)
				};
		
		System.out.println(Arrays.toString(stu));
		Arrays.sort(stu);
		System.out.println(Arrays.toString(stu));

	}

}
