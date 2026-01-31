package com.arrays;

public class Sumof_array {

	public static void main(String[] args) {
		int []numbers= {75,80,99,55,99};
		int sum=0;
		for(int i=0;i<numbers.length;i++) {
			sum+=numbers[i];
		}
		System.out.println(sum);
		for(int total:numbers) {
			sum+=total;
		}
		System.out.println(sum);
	}

}
