package com.arrays;

public class Reverse_array {

	public static void main(String[] args) {
		int[] marks= {10,20,30,40,50};
		int[] rev=new int[marks.length];
		int index=marks.length-1;
		for(int i=marks.length-1;i>=0;i--) {
			System.out.println(marks[i]);
		}
		System.out.println("------------------");
		for(int num:marks) {
			rev[index]=num;
			index--;
			
		}
		for(int num:rev) {
			System.out.println(num);
			
		}


	}

}
